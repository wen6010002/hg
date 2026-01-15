package cn.szhg.admin.domain.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.szhg.admin.domain.constant.CacheNameConstant;
import cn.szhg.admin.domain.entity.SysMenu;
import cn.szhg.admin.domain.entity.SysUser;
import cn.szhg.admin.domain.entity.convertor.SysMenuConvertor;
import cn.szhg.admin.domain.entity.request.MenuPageQueryRequest;
import cn.szhg.admin.domain.entity.request.MenuRequest;
import cn.szhg.admin.domain.service.SysMenuService;
import cn.szhg.admin.domain.service.SysPermissionMenuService;
import cn.szhg.admin.domain.service.SysRolePermissionService;
import cn.szhg.admin.domain.service.SysUserService;
import cn.szhg.admin.infrastructure.exception.AdminErrorCode;
import cn.szhg.admin.infrastructure.mysql.mapper.SysMenuMapper;
import cn.szhg.api.admin.constant.MenuTypeEnum;
import cn.szhg.api.minio.data.response.UploadResponse;
import cn.szhg.api.minio.service.MinioFacadeService;
import cn.szhg.base.response.SingleResponse;
import cn.szhg.base.utils.MinioDirectUploader;
import cn.szhg.api.admin.response.data.MenhuMenuVo;
import cn.szhg.api.admin.response.data.MenuInfo;
import cn.szhg.api.admin.response.data.Meta;
import cn.szhg.api.admin.response.data.PermissionInfo;
import cn.szhg.base.exception.BizException;
import cn.szhg.base.response.PageResponse;
import com.alicp.jetcache.Cache;
import com.alicp.jetcache.CacheManager;
import com.alicp.jetcache.anno.CacheType;
import com.alicp.jetcache.template.QuickConfig;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author lichong
 * @description 针对表【sys_menu】的数据库操作Service实现
 * @createDate 2025-04-16 10:40:50
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SysMenuServiceImpl extends ServiceImpl<SysMenuMapper, SysMenu>
        implements SysMenuService {

    private static final String ICON_BUCKET_NAME = "static-icon";
    private static final String ICON_URI = "icon";

    private final SysRolePermissionService sysRolePermissionService;

    private final SysPermissionMenuService sysPermissionMenuService;

    private final CacheManager cacheManager;

    private Cache<String, List<MenhuMenuVo>> userMenuParentCache;

    private final SysUserService sysUserService;

    private final MinioFacadeService minioFacadeService;


    @PostConstruct
    public void init() {
        QuickConfig idQc = QuickConfig.newBuilder(CacheNameConstant.USER_MENHU_INFO_BY_USER_ID)
                .cacheType(CacheType.BOTH)
                .syncLocal(true)
                .expire(Duration.ofSeconds(CacheNameConstant.USER_MENHU_INFO_CACHE_EXPIRE))
                .build();
        userMenuParentCache = cacheManager.getOrCreateCache(idQc);
    }

    @Override
    //@Cached(name = CacheNameConstant.USER_MENHU_INFO_BY_USER_ID, key = "#userId", expire = CacheNameConstant.USER_MENHU_INFO_CACHE_EXPIRE,syncLocal = true, cacheType = CacheType.BOTH)
    public List<MenhuMenuVo> getMenhuMenu(String userId) {
        //获取当前用户信息
        SysUser sysUser = sysUserService.getById(userId);
        // 获取门户导航栏菜单并判断是否能进行访问
        // 1.查询门户菜单
        List<SysMenu> sysMenuList = baseMapper.getMenhuMenu(MenuTypeEnum.MENHU.name());

        // 2.查询用户菜单信息
        List<String> menuIdsByUserId = this.getMenuIdsByUserId(userId, MenuTypeEnum.MENHU.name());

        //3.将sysMenuList转化为 List<MenhuMenuVo> sysMenuVoList 通过权限id比对来设置visitFlag
        List<MenhuMenuVo> sysMenuVoList = sysMenuList.stream()
                .map(sysMenu -> {
                    MenhuMenuVo menhuMenuVo = new MenhuMenuVo();
                    menhuMenuVo.setId(sysMenu.getId());
                    menhuMenuVo.setName(sysMenu.getName());
                    menhuMenuVo.setUrl("5".equals(sysMenu.getParentId()) ? sysMenu.getUrl() + "?code=" + sysUser.getUsername() :sysMenu.getUrl());
                    menhuMenuVo.setVisitFlag("4".equals(sysMenu.getParentId()) || menuIdsByUserId.contains(sysMenu.getId()));
                    menhuMenuVo.setParentId(sysMenu.getParentId());
                    menhuMenuVo.setSort(sysMenu.getSort());
                    return menhuMenuVo;
                })
                .collect(Collectors.toCollection(ArrayList::new));


        //4.通过父级id来设置childMenhuMenu
        for (int i = 0; i < sysMenuVoList.size(); i++) {
            MenhuMenuVo sysMenuVo = sysMenuVoList.get(i);
            for (MenhuMenuVo childMenhuMenuVo : sysMenuVoList) {
                if (sysMenuVo.getId().equals(childMenhuMenuVo.getParentId())) {
                    if(CollUtil.isEmpty(sysMenuVo.getChildMenhuMenu()))sysMenuVo.setChildMenhuMenu(new ArrayList<>());
                    sysMenuVo.getChildMenhuMenu().add(childMenhuMenuVo);
                }
            }
        }
        return sysMenuVoList.stream()
                .filter(sysMenuVo -> StringUtils.isNotBlank(sysMenuVo.getParentId()) && CollUtil.isNotEmpty(sysMenuVo.getChildMenhuMenu()))
                .collect(Collectors.toList());
    }

    @Override
    public List<String> getMenuIdsByUserId(String userId, String type) {
        // 1.查询用户对应的权限
        List<PermissionInfo> permissions = sysRolePermissionService.getPermissionsByUserId(userId);

        if (permissions.isEmpty()) {
            return new ArrayList<>();
        }
        // 2.将权限转化为权限id
        List<String> permissionIds = permissions.stream()
                .map(PermissionInfo::getId)
                .toList();
        // 2.查询获取权限对应的菜单
        return baseMapper.getMenuIdsByPermissionIds(permissionIds, type);
    }

    @Override
    public List<MenuInfo> getMenusByUserId(String userId, String type) {

        //1. 直接调用Mapper中的方法查询用户对应的所有菜单
        List<String> menuIds = this.getMenuIdsByUserId(userId, type);
        // 2.通过menuIdsByUserId来查询用户对应的所有菜单
        if (menuIds.isEmpty()) {
            return new ArrayList<>();
        }
        //3. 使用 mp来查询sysMenu
        LambdaQueryWrapper<SysMenu> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(SysMenu::getId, menuIds);
        wrapper.last("ORDER BY IFNULL(sort, 999999) ASC");
        List<SysMenu> sysMenus = baseMapper.selectList(wrapper);

        //3. 将sysMenu转化为MenuInfo
        List<MenuInfo> menuInfos = SysMenuConvertor.INSTANCE.mapToVo(sysMenus);
        //4.并通过父级id来设置childMenu
        return buildTree(menuInfos);
    }

    @Override
    public List<MenuInfo> getMenusByRoleId(String roleId, String type) {
        // 1.查询角色对应的权限
        List<PermissionInfo> permissions = sysRolePermissionService.getPermissionsByRoleId(roleId);
        List<String> permissionIds = permissions.stream()
                .map(PermissionInfo::getId)
                .collect(Collectors.toList());
        if (permissionIds.isEmpty()) {
            return new ArrayList<>();
        }
        // 2.查询获取权限对应的菜单
        List<String> menuIds = baseMapper.getMenuIdsByPermissionIds(permissionIds, type);
        if (menuIds.isEmpty()) {
            return new ArrayList<>();
        }
        // 3.使用 mp来查询sysMenu
        LambdaQueryWrapper<SysMenu> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(SysMenu::getId, menuIds);
        wrapper.last("ORDER BY IFNULL(sort, 999999) ASC");
        List<SysMenu> sysMenus = baseMapper.selectList(wrapper);
        // 3.将sysMenu转化为MenuInfo
        List<MenuInfo> menuInfos = SysMenuConvertor.INSTANCE.mapToVo(sysMenus);
        // 4.并通过父级id来设置childMenu
        return buildTree(menuInfos);
    }

    @Override
    public List<String> getPermissionsIdByType(String type) {
        return this.baseMapper.getPermissionsIdByType(type);
    }

    @Override
    public PageResponse<SysMenu> pageQuery(MenuPageQueryRequest request) {

        if (request.getCurrentPage() <= 0 || request.getPageSize() <= 0) {
            return PageResponse.empty();
        }

        boolean hasName = StringUtils.isNotBlank(request.getName());
        boolean hasType = StringUtils.isNotBlank(request.getType());

        // ------- 情况1：按名称查询，返回匹配的菜单及其子菜单组成的树 -------
        if (hasName) {
            // 查找名称匹配的菜单（精准匹配或模糊匹配）
            LambdaQueryWrapper<SysMenu> nameWrapper = new LambdaQueryWrapper<>();
            nameWrapper.like(SysMenu::getName, request.getName());
            nameWrapper.eq(hasType, SysMenu::getType, request.getType());
            nameWrapper.last("ORDER BY IFNULL(sort, 999999) ASC");

            Page<SysMenu> page = this.page(buildPage(request), nameWrapper);
            List<SysMenu> matchedMenus = page.getRecords();

            if (matchedMenus.isEmpty()) {
                return PageResponse.of(matchedMenus, 0, request.getPageSize(), request.getCurrentPage());
            }

            // 获取匹配菜单的ID列表
            List<String> matchedIds = matchedMenus.stream().map(SysMenu::getId).toList();

            // 递归查询所有后代子菜单
            List<SysMenu> allDescendants = new ArrayList<>();
            collectDescendantMenus(matchedIds, request.getType(), hasType, allDescendants);

            // 构建 parentId -> children 映射
            Map<String, List<SysMenu>> childrenMap = allDescendants.stream()
                    .collect(Collectors.groupingBy(SysMenu::getParentId));

            // 递归挂载子菜单
            buildSysMenuTreeRecursive(matchedMenus, childrenMap);

            // 设置meta字段
            setMetaForMenus(matchedMenus);

            return PageResponse.of(
                    matchedMenus,
                    (int) page.getTotal(),
                    request.getPageSize(),
                    request.getCurrentPage()
            );
        }

        // ------- 情况2：仅按类型查询，返回该类型的菜单树 -------
        if (hasType) {
            // 查询该类型的顶级菜单（分页）
            LambdaQueryWrapper<SysMenu> parentWrapper = new LambdaQueryWrapper<>();
            parentWrapper.eq(SysMenu::getType, request.getType());
            parentWrapper.isNull(SysMenu::getParentId);
            parentWrapper.last("ORDER BY IFNULL(sort, 999999) ASC");

            Page<SysMenu> page = this.page(buildPage(request), parentWrapper);
            List<SysMenu> parentNodes = page.getRecords();

            // 查询该类型的所有子菜单
            LambdaQueryWrapper<SysMenu> childWrapper = new LambdaQueryWrapper<>();
            childWrapper.eq(SysMenu::getType, request.getType());
            childWrapper.isNotNull(SysMenu::getParentId);
            childWrapper.last("ORDER BY IFNULL(sort, 999999) ASC");
            List<SysMenu> childNodes = this.list(childWrapper);

            // 如果没有该类型的父菜单，直接返回子菜单列表
            if (parentNodes.isEmpty() && !childNodes.isEmpty()) {
                // 对子菜单进行分页处理
                int total = childNodes.size();
                int start = (request.getCurrentPage() - 1) * request.getPageSize();
                int end = Math.min(start + request.getPageSize(), total);

                List<SysMenu> pagedChildNodes = start < total ? childNodes.subList(start, end) : new ArrayList<>();

                // 设置meta字段
                setMetaForMenus(pagedChildNodes);

                return PageResponse.of(
                        pagedChildNodes,
                        total,
                        request.getPageSize(),
                        request.getCurrentPage()
                );
            }

            // 构建 parentId -> children 映射
            Map<String, List<SysMenu>> childrenMap = childNodes.stream()
                    .collect(Collectors.groupingBy(SysMenu::getParentId));

            // 递归挂载子菜单
            buildSysMenuTreeRecursive(parentNodes, childrenMap);

            // 设置meta字段
            setMetaForMenus(parentNodes);

            return PageResponse.of(
                    parentNodes,
                    (int) page.getTotal(),
                    request.getPageSize(),
                    request.getCurrentPage()
            );
        }

        // ------- 情况3：无查询条件，返回所有菜单树 -------

        // 查顶级菜单（分页）
        LambdaQueryWrapper<SysMenu> wrapper = new LambdaQueryWrapper<>();
        wrapper.isNull(SysMenu::getParentId);
        wrapper.last("ORDER BY IFNULL(sort, 999999) ASC");

        Page<SysMenu> page = this.page(buildPage(request), wrapper);
        List<SysMenu> parentNodes = page.getRecords();

        // 查询所有子菜单
        LambdaQueryWrapper<SysMenu> childWrapper = new LambdaQueryWrapper<>();
        childWrapper.isNotNull(SysMenu::getParentId);
        childWrapper.last("ORDER BY IFNULL(sort, 999999) ASC");
        List<SysMenu> childNodes = this.list(childWrapper);

        // 构建 parentId -> children 映射
        Map<String, List<SysMenu>> childrenMap = childNodes.stream()
                .collect(Collectors.groupingBy(SysMenu::getParentId));

        // 递归挂载子菜单
        buildSysMenuTreeRecursive(parentNodes, childrenMap);

        // 设置meta字段
        setMetaForMenus(parentNodes);

        return PageResponse.of(
                parentNodes,
                (int) page.getTotal(),
                request.getPageSize(),
                request.getCurrentPage()
        );
    }


    private Page<SysMenu> buildPage(MenuPageQueryRequest request) {
        return new Page<>(request.getCurrentPage(), request.getPageSize());
    }

    /**
     * 为菜单及其子菜单递归设置meta字段
     */
    private void setMetaForMenus(List<SysMenu> menus) {
        if (menus == null) {
            return;
        }
        for (SysMenu menu : menus) {
            Meta meta = new Meta();
            meta.setTitle(menu.getName());
            menu.setMeta(meta);
            if (menu.getChildren() != null) {
                setMetaForMenus(menu.getChildren());
            }
        }
    }

    /**
     * 递归构建SysMenu树形结构
     * @param parentNodes 父级菜单列表
     * @param childrenMap parentId -> children 映射
     */
    private void buildSysMenuTreeRecursive(List<SysMenu> parentNodes, Map<String, List<SysMenu>> childrenMap) {
        if (parentNodes == null || parentNodes.isEmpty()) {
            return;
        }
        for (SysMenu parent : parentNodes) {
            List<SysMenu> children = childrenMap.get(parent.getId());
            if (children != null && !children.isEmpty()) {
                parent.setChildren(children);
                // 递归为子菜单挂载它们的子菜单
                buildSysMenuTreeRecursive(children, childrenMap);
            }
        }
    }

    /**
     * 递归收集所有后代菜单
     * @param parentIds 父级ID列表
     * @param type 菜单类型
     * @param hasType 是否有类型过滤
     * @param result 收集结果列表
     */
    private void collectDescendantMenus(List<String> parentIds, String type, boolean hasType, List<SysMenu> result) {
        if (parentIds == null || parentIds.isEmpty()) {
            return;
        }

        // 查询直接子菜单
        LambdaQueryWrapper<SysMenu> childWrapper = new LambdaQueryWrapper<>();
        childWrapper.in(SysMenu::getParentId, parentIds);
        childWrapper.eq(hasType, SysMenu::getType, type);
        childWrapper.last("ORDER BY IFNULL(sort, 999999) ASC");
        List<SysMenu> children = this.list(childWrapper);

        if (children.isEmpty()) {
            return;
        }

        // 添加到结果列表
        result.addAll(children);

        // 递归查询子菜单的子菜单
        List<String> childIds = children.stream().map(SysMenu::getId).toList();
        collectDescendantMenus(childIds, type, hasType, result);
    }

    private List<MenuInfo> buildTree(List<MenuInfo> menuInfos) {
        Map<String, MenuInfo> menuInfoMap = menuInfos.stream()
                .collect(Collectors.toMap(MenuInfo::getId, menuInfo -> menuInfo));

        //构建树形结构
        List<MenuInfo> root = new ArrayList<>();
        //构建属性结果
        for (MenuInfo current : menuInfos) {
            //获取当前
            if (current != null) {
                // 设置meta字段
                Meta meta = new Meta();
                meta.setTitle(current.getName());
                current.setMeta(meta);

                if (StringUtils.isBlank(current.getParentId())) {
                    root.add(current);
                } else {
                    MenuInfo parent = menuInfoMap.get(current.getParentId());
                    if (parent != null) {
                        if (parent.getChildMenu() == null) {
                            parent.setChildMenu(new ArrayList<>());
                        }
                        parent.getChildMenu().add(current);
                    }
                }
            }

        }
        return root;

    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String createMenu(MenuRequest request) {
        // 验证父菜单是否存在（如果有parentId）
        if (StringUtils.isNotBlank(request.getParentId())) {
            SysMenu parentMenu = this.getById(request.getParentId());
            if (parentMenu == null) {
                throw new BizException(AdminErrorCode.MENU_PARENT_NOT_FOUND);
            }
        }

        // 创建菜单实体
        SysMenu sysMenu = new SysMenu();
        BeanUtils.copyProperties(request, sysMenu);
        // 如果前端传了id，使用前端传的id；否则让MyBatis Plus自动生成
        if (StringUtils.isNotBlank(request.getId())) {
            sysMenu.setId(request.getId());
        }

        // 保存菜单
        this.save(sysMenu);

        // 保存权限菜单关联
        if (CollUtil.isNotEmpty(request.getAuths())) {
            sysPermissionMenuService.updateMenuPermissions(sysMenu.getId(), request.getAuths());
        }

        return sysMenu.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateMenu(MenuRequest request) {
        // 验证菜单是否存在
        SysMenu existingMenu = this.getById(request.getId());
        if (existingMenu == null) {
            throw new BizException(AdminErrorCode.MENU_NOT_FOUND);
        }

        // 更新菜单
        SysMenu updateMenu = new SysMenu();
        BeanUtils.copyProperties(request, updateMenu);
        boolean result = this.updateById(updateMenu);

        // 更新权限菜单关联
        if (request.getAuths() != null) {
            sysPermissionMenuService.updateMenuPermissions(request.getId(), request.getAuths());
        }

        return result;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteMenuWithChildren(String menuId) {
        // 验证菜单是否存在
        SysMenu menu = this.getById(menuId);
        if (menu == null) {
            throw new BizException(AdminErrorCode.MENU_NOT_FOUND);
        }

        // 递归删除所有子菜单及其权限关联
        deleteMenuAndChildrenRecursive(menuId);
        return true;
    }

    /**
     * 递归删除菜单及其所有子菜单
     * @param menuId 菜单ID
     */
    private void deleteMenuAndChildrenRecursive(String menuId) {
        // 查询所有子菜单
        LambdaQueryWrapper<SysMenu> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysMenu::getParentId, menuId);
        List<SysMenu> children = this.list(wrapper);

        // 递归删除所有子菜单
        for (SysMenu child : children) {
            deleteMenuAndChildrenRecursive(child.getId());
        }

        // 删除当前菜单的权限关联
        sysPermissionMenuService.deleteByMenuId(menuId);

        // 删除当前菜单
        this.removeById(menuId);
    }

    @Override
    public Map<String, Object> uploadMenuIcon(Long menuId, MultipartFile file) {
        // 1. 参数校验
        if (file == null || file.isEmpty()) {
            throw new BizException(AdminErrorCode.INVALID_FILE);
        }
        if (menuId == null) {
            throw new BizException(AdminErrorCode.INVALID_MENU_ID);
        }

        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null || !isValidImageFile(originalFilename)) {
            throw new BizException(AdminErrorCode.INVALID_FILE_TYPE);
        }

        // 2. 验证菜单是否存在
        SysMenu menu = this.getById(menuId);
        if (menu == null) {
            throw new BizException(AdminErrorCode.MENU_NOT_FOUND);
        }

        // 3. 获取上传预签名URL
        SingleResponse<UploadResponse> response = minioFacadeService.requestUploadUrl(
                ICON_BUCKET_NAME,
                originalFilename,
                ICON_URI,
                menuId
        );

        if (!Boolean.TRUE.equals(response.getSuccess()) || response.getData() == null) {
            log.error("获取上传URL失败: {}", response.getResponseMessage());
            throw new BizException(AdminErrorCode.UPLOAD_URL_FAILED);
        }

        UploadResponse uploadResponse = response.getData();

        // 从uploadUrl中提取文件名（格式: http://host/bucket/path/filename?params）
        String minioFileName = extractFileNameFromUrl(uploadResponse.getUploadUrl());

        // 4. 通过预签名URL上传文件到MinIO
        Boolean uploadResult = MinioDirectUploader.upload(file, uploadResponse.getUploadUrl());
        if (!Boolean.TRUE.equals(uploadResult)) {
            throw new BizException(AdminErrorCode.FILE_UPLOAD_FAILED);
        }

        // 5. 更新菜单表的menu_icon字段（只存储MinIO文件路径，不存储完整预览URL）
        menu.setMenuIcon(minioFileName);
        this.updateById(menu);
        log.info("菜单图标更新成功, menuId: {}, minioFileName: {}", menuId, minioFileName);

        // 6. 获取图片预览URL用于返回给前端（minioFileName已包含路径，uri传空）
        SingleResponse<String> previewResponse = minioFacadeService.getPreviewUrl(
                minioFileName,
                ICON_BUCKET_NAME,
                ""
        );

        String iconUrl = null;
        if (Boolean.TRUE.equals(previewResponse.getSuccess()) && previewResponse.getData() != null) {
            iconUrl = previewResponse.getData();
        }

        // 7. 返回文件信息
        Map<String, Object> result = new HashMap<>();
        result.put("fileId", uploadResponse.getFileId());
        result.put("fileName", minioFileName);
        result.put("bucketName", ICON_BUCKET_NAME);
        result.put("iconUrl", iconUrl);

        return result;
    }

    /**
     * 从预签名URL中提取文件路径
     * URL格式: http://host/bucket/path/filename?params
     */
    private String extractFileNameFromUrl(String uploadUrl) {
        if (uploadUrl == null || uploadUrl.isEmpty()) {
            return null;
        }
        try {
            // 去掉查询参数
            String urlWithoutParams = uploadUrl.split("\\?")[0];
            // 获取bucket后面的路径部分（即去掉协议、host、bucket）
            // 格式: http://host/bucket/icon/filename.ext
            String[] parts = urlWithoutParams.split("/");
            // 找到bucket名称的位置，之后的就是文件路径
            StringBuilder fileName = new StringBuilder();
            boolean foundBucket = false;
            for (String part : parts) {
                if (foundBucket) {
                    if (fileName.length() > 0) {
                        fileName.append("/");
                    }
                    fileName.append(part);
                }
                if (ICON_BUCKET_NAME.equals(part)) {
                    foundBucket = true;
                }
            }
            return fileName.toString();
        } catch (Exception e) {
            log.error("解析uploadUrl失败: {}", uploadUrl, e);
            return null;
        }
    }

    /**
     * 验证是否为有效的图片文件
     */
    private boolean isValidImageFile(String filename) {
        String lowerName = filename.toLowerCase();
        return lowerName.endsWith(".jpg") || lowerName.endsWith(".jpeg")
                || lowerName.endsWith(".png") || lowerName.endsWith(".gif")
                || lowerName.endsWith(".svg");
    }
}




