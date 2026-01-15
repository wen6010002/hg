package cn.szhg.admin.controller.userManagement;

import cn.szhg.admin.domain.constant.MenuTypeEnum;
import cn.szhg.admin.domain.entity.SysMenu;
import cn.szhg.admin.domain.entity.request.MenuPageQueryRequest;
import cn.szhg.admin.domain.entity.request.MenuRequest;
import cn.szhg.admin.domain.service.SysMenuService;
import cn.szhg.api.minio.data.response.UploadResponse;
import cn.szhg.api.minio.service.MinioFacadeService;
import cn.szhg.base.response.SingleResponse;
import cn.szhg.base.utils.MinioDirectUploader;
import cn.szhg.web.vo.Result;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/system/menu")
public class MenuManagementController {

    private static final String ICON_BUCKET_NAME = "static-icon";
    private static final String ICON_URI = "icon";

    private final SysMenuService sysMenuService;
    private final MinioFacadeService minioFacadeService;

    /**
     * 分页查询菜单列表
     * @param request 分页查询请求参数
     * @return 菜单分页数据
     */
    @GetMapping("/page")
    public Result<?> getPage(MenuPageQueryRequest request) {
        return Result.success(sysMenuService.pageQuery(request));
    }

    /**
     * 根据ID查询菜单详细信息
     * @param id 菜单ID
     * @return 菜单详细信息
     */
    @GetMapping("/{id}")
    public Result<SysMenu> getMenuById(@PathVariable String id) {
        SysMenu menu = sysMenuService.getById(id);
        if (menu == null) {
            return Result.error("MENU_NOT_FOUND", "菜单不存在");
        }
        return Result.success(menu);
    }

    /**
     * 获取所有菜单类型
     * @return 菜单类型列表
     */
    @GetMapping("/types")
    public Result<List<Map<String, String>>> getMenuTypes() {
        List<Map<String, String>> menuTypes = Arrays.stream(MenuTypeEnum.values())
                .map(type -> {
                    Map<String, String> map = new HashMap<>();
                    map.put("value", type.getValue());
                    map.put("label", type.getLabel());
                    return map;
                })
                .collect(Collectors.toList());
        return Result.success(menuTypes);
    }

    /**
     * 创建菜单
     * @param request 菜单请求参数（parentId为空时创建父菜单，不为空时创建子菜单）
     * @return 创建成功的菜单ID
     */
    @PostMapping
    public Result<String> createMenu(@RequestBody MenuRequest request) {
        // 根据parentId判断是创建父菜单还是子菜单
        if (request.getParentId() == null || request.getParentId().trim().isEmpty()) {
            // 创建父菜单，确保parentId为null
            request.setParentId(null);
        }
        String menuId = sysMenuService.createMenu(request);
        return Result.success(menuId);
    }

    /**
     * 更新菜单
     * @param request 菜单请求参数
     * @return 更新是否成功
     */
    @PutMapping
    public Result<Boolean> updateMenu(@RequestBody MenuRequest request) {
        if (request.getId() == null || request.getId().trim().isEmpty()) {
            return Result.error("INVALID_PARAM", "菜单ID不能为空");
        }
        boolean success = sysMenuService.updateMenu(request);
        return Result.success(success);
    }

    /**
     * 删除菜单（级联删除所有子菜单）
     * @param id 菜单ID
     * @return 删除是否成功
     */
    @DeleteMapping("/{id}")
    public Result<Boolean> deleteMenu(@PathVariable String id) {
        boolean success = sysMenuService.deleteMenuWithChildren(id);
        return Result.success(success);
    }

    /**
     * 上传菜单图标图片
     * @param file 图标图片文件
     * @param menuId 菜单ID（关联菜单表主键）
     * @return 上传结果，包含文件ID和访问路径
     */
    @PostMapping("/upload/image")
    public Result<Map<String, Object>> uploadIconImage(
            @RequestParam("file") MultipartFile file,
            @RequestParam("menuId") Long menuId) {
        if (file == null || file.isEmpty()) {
            return Result.error("INVALID_FILE", "请选择要上传的图片文件");
        }

        if (menuId == null) {
            return Result.error("INVALID_PARAM", "菜单ID不能为空");
        }

        // 验证文件类型
        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null || !isValidImageFile(originalFilename)) {
            return Result.error("INVALID_FILE_TYPE", "仅支持 jpg、jpeg、png、gif、svg 格式的图片");
        }

        try {
            // 1. 获取上传预签名URL（mainId关联菜单表主键）
            SingleResponse<UploadResponse> response = minioFacadeService.requestUploadUrl(
                    ICON_BUCKET_NAME,
                    originalFilename,
                    ICON_URI,
                    menuId
            );

            if (!Boolean.TRUE.equals(response.getSuccess()) || response.getData() == null) {
                log.error("获取上传URL失败: {}", response.getResponseMessage());
                return Result.error("UPLOAD_FAILED", "获取上传URL失败");
            }

            UploadResponse uploadResponse = response.getData();

            // 2. 通过预签名URL上传文件到MinIO
            Boolean uploadResult = MinioDirectUploader.upload(file, uploadResponse.getUploadUrl());
            if (!Boolean.TRUE.equals(uploadResult)) {
                return Result.error("UPLOAD_FAILED", "文件上传失败");
            }

            // 3. 返回文件信息
            Map<String, Object> result = new HashMap<>();
            result.put("fileId", uploadResponse.getFileId());
            result.put("fileName", uploadResponse.getMinioFileName());
            result.put("bucketName", uploadResponse.getBucketName());

            return Result.success(result);
        } catch (Exception e) {
            log.error("上传图标图片失败", e);
            return Result.error("UPLOAD_FAILED", "上传图标图片失败: " + e.getMessage());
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
