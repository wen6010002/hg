//package cn.szhg.tduck.web.controller.system;
//
//import cn.hutool.http.HtmlUtil;
//import cn.szhg.tduck.common.constant.CommonConstants;
//import cn.szhg.tduck.common.util.QueryWrapperUtils;
//import cn.szhg.tduck.common.util.Result;
//import cn.szhg.tduck.common.util.SecurityUtils;
//import cn.szhg.tduck.system.entity.SysAnnounceEntity;
//import cn.szhg.tduck.system.entity.SysAnnounceSendEntity;
//import cn.szhg.tduck.system.service.SysAnnouncementSendService;
//import cn.szhg.tduck.system.service.SysAnnouncementService;
//import cn.szhg.tduck.system.vo.AnnouncementSendVO;
//import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
//import com.baomidou.mybatisplus.core.metadata.IPage;
//import com.baomidou.mybatisplus.core.toolkit.Wrappers;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//
//
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.http.HttpStatus;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.servlet.ModelAndView;
//
//import java.time.LocalDateTime;
//import java.util.List;
//import java.util.stream.Collectors;
//
//
///**
// * 通知公告
// *
// * @author : tduck
// */
//@Tag(name = "通知公告模块")
//@Slf4j
//@RestController
//@RequiredArgsConstructor
//@RequestMapping("/sys/announce")
//public class SysAnnouncementController {
//
//    private final SysAnnouncementService sysAnnouncementService;
//    private final SysAnnouncementSendService sysAnnouncementSendService;
//
//    /**
//     * 通知分页列表查询
//     */
//    @Operation(summary = "通知分页列表查询")
//    @GetMapping(value = "/page")
//    public Result<IPage<SysAnnounceEntity>> queryPage(SysAnnounceEntity sysAnnouncement, Page<SysAnnounceEntity> page) {
//        QueryWrapper<SysAnnounceEntity> queryWrapper = QueryWrapperUtils.toSimpleQuery(sysAnnouncement);
//        queryWrapper.eq("del_flag", "0");
//        return Result.success(sysAnnouncementService.page(page, queryWrapper));
//    }
//
//    /**
//     * 添加
//     */
//    @Operation(summary = "添加")
//    @PostMapping
//    @PreAuthorize("@ss.hasPermi('sys:announcement:save')")
//    public Result<?> save(@RequestBody SysAnnounceEntity sysAnnouncement) {
//        // 标题处理xss攻击的问题
//        String title = HtmlUtil.filter(sysAnnouncement.getTitle());
//        sysAnnouncement.setTitle(title);
//        sysAnnouncement.setDelFlag(CommonConstants.FLAG_NO);
//        //未发布
//        sysAnnouncement.setSender(SecurityUtils.getUsername());
//        sysAnnouncement.setCreateBy(SecurityUtils.getUsername());
//        sysAnnouncement.setSendStatus(SysAnnounceEntity.SendStatusEnum.NO_SEND);
//        //sysAnnouncementService.saveAnnouncement(sysAnnouncement);
//        return Result.success();
//    }
//
//    /**
//     * 编辑
//     */
//    @Operation(summary = "编辑")
//    @PutMapping
//    @PreAuthorize("@ss.hasPermi('sys:announcement:update')")
//    public Result<?> update(@RequestBody SysAnnounceEntity sysAnnouncement) {
//        //标题处理xss攻击的问题
//        String title = HtmlUtil.filter(sysAnnouncement.getTitle());
//        sysAnnouncement.setTitle(title);
//        sysAnnouncement.setUpdateBy(SecurityUtils.getUsername());
//        sysAnnouncementService.updateAnnouncement(sysAnnouncement);
//        return Result.success();
//    }
//
//    /**
//     * 通过id删除
//     */
//    @Operation(summary = "通过id删除")
//    @DeleteMapping("/{ids}")
//    @PreAuthorize("@ss.hasPermi('sys:announcement:delete')")
//    public Result<?> delete(@PathVariable List<String> ids) {
//        List<SysAnnounceEntity> announcementList = ids.stream().map(id -> {
//            SysAnnounceEntity announcement = new SysAnnounceEntity();
//            announcement.setDelFlag(CommonConstants.FLAG_YES);
//            announcement.setId(id);
//            return announcement;
//        }).collect(Collectors.toList());
//        //sysAnnouncementService.updateBatchById(announcementList);
//        return Result.success();
//    }
//
//    /**
//     * 通过id查询
//     */
//    @Operation(summary = "通过id查询")
//    @GetMapping("/{id}")
//    @PreAuthorize("@ss.hasPermi('sys:announcement:query')")
//    public Result<?> getInfo(@PathVariable(name = "id") String id) {
//        return Result.success(sysAnnouncementService.getById(id));
//    }
//
//    /**
//     * 更新发布操作
//     */
//    @Operation(summary = "更新发布操作")
//    @PostMapping("/release/{id}")
//    @PreAuthorize("@ss.hasPermi('sys:announcement:release')")
//    public Result<?> releaseAnnouncement(@PathVariable(name = "id") String id) {
//        SysAnnounceEntity sysAnnouncement = sysAnnouncementService.getById(id);
//        if (sysAnnouncement != null) {
//            sysAnnouncement.setSendStatus(SysAnnounceEntity.SendStatusEnum.HAS_SEND);
//            sysAnnouncement.setSendTime(LocalDateTime.now());
//            String currentUsername = SecurityUtils.getUsername();
//            sysAnnouncement.setSender(currentUsername);
//            boolean update = sysAnnouncementService.updateById(sysAnnouncement);
//            // todo 注解掉了可能影響使用
////            if (update) {
////                if (sysAnnouncement.getMsgType().equals(SysAnnounceEntity.MsgTypeEnum.ALL)) {
////                    WsSessionManager.sendMessage(WsMessage.builder().msgType(WsMessage.MsgType.SYS_MSG).body(sysAnnouncement).build());
////                } else {
////                    String[] userIdList = StrUtil.splitToArray(sysAnnouncement.getUserIds(), ",");
////                    WsSessionManager.sendMessage(userIdList, WsMessage.builder().msgType(WsMessage.MsgType.SYS_MSG).body(sysAnnouncement).build());
////                }
////            }
//        }
//        return Result.success();
//    }
//
//    /**
//     * 更新撤销操作
//     */
//    @Operation(summary = "更新撤销操作")
//    @PostMapping("/revoke/{id}")
//    @PreAuthorize("@ss.hasPermi('sys:announcement:revoke')")
//    public Result<?> revokeAnnouncement(@PathVariable(name = "id") String id) {
//        SysAnnounceEntity sysAnnouncement = sysAnnouncementService.getById(id);
//        if (sysAnnouncement != null) {
//            //撤销发布
//            sysAnnouncement.setSendStatus(SysAnnounceEntity.SendStatusEnum.HAS_CANCLE);
//            sysAnnouncement.setCancelTime(LocalDateTime.now());
//            boolean ok = sysAnnouncementService.updateById(sysAnnouncement);
//            if (ok) {
//                return Result.successMsg("撤回消息成功");
//            }
//        }
//        return Result.failed("撤回消息失败");
//    }
//
//    /**
//     * 通告查看详情页面
//     * 直接跳转到详情页面
//     */
//    @Operation(summary = "通告查看详情页面")
//    @GetMapping("/show/{id}")
//    public ModelAndView showContent(ModelAndView modelAndView, @PathVariable("id") String id) {
//        SysAnnounceEntity announcement = sysAnnouncementService.getById(id);
//        if (announcement != null) {
//            modelAndView.addObject("data", announcement);
//            modelAndView.setViewName("announce/showContent");
//            return modelAndView;
//        }
//        modelAndView.setStatus(HttpStatus.NOT_FOUND);
//        return modelAndView;
//    }
//
//    /**
//     * 获取我未读的通知列表
//     */
//    @Operation(summary = "获取我未读的通知列表")
//    @GetMapping("/unread/list")
//    public Result<?> getUnReadAnnouncementList() {
//        return sysAnnouncementSendService.getUnReadAnnouncementList();
//    }
//
//    /**
//     * 查询我可以读的最近10条消息列表
//     */
//    @Operation(summary = "查询我可以读的最近10条消息列表")
//    @GetMapping("/recent/list")
//    public Result<?> getMyCanReadAnnouncementList() {
//        return sysAnnouncementSendService.getMyCanReadAnnouncementList();
//    }
//
//    /***
//     *  通知列表 返回最新未读分类数据 查询接收人为全部的消息列表
//     */
//    @Operation(summary = "通知列表 返回最新未读分类数据 查询接收人为全部的消息补全")
//    @GetMapping("/notice")
//    public Result<?> getAnnounceNotice() {
//        return sysAnnouncementSendService.getAnnounceNotice();
//    }
//
//    /**
//     * 获取我的所有消息
//     */
//    @Operation(summary = "获取我的所有消息")
//    @GetMapping(value = "/getMyAnnouncementSend")
//    public Result<?> getMyAnnouncementSend(AnnouncementSendVO announcementSendModel, Page<AnnouncementSendVO> page) {
//        String userId = SecurityUtils.getUserId();
//        announcementSendModel.setUserId(userId);
//        Page<AnnouncementSendVO> myAnnouncementSendPage = sysAnnouncementSendService.getMyAnnouncementSendPage(page, announcementSendModel);
//        return Result.success(myAnnouncementSendPage);
//    }
//
//    /**
//     * 标记已读
//     */
//    @Operation(summary = "标记已读")
//    @PutMapping(value = "/read/{id}")
//    public Result<?> read(@PathVariable("id") String id) {
//        SysAnnounceSendEntity announcementSend = new SysAnnounceSendEntity();
//        announcementSend.setReadTime(LocalDateTime.now());
//        announcementSend.setReadFlag("1");
//        sysAnnouncementSendService.update(announcementSend, Wrappers.<SysAnnounceSendEntity>lambdaUpdate().eq(SysAnnounceSendEntity::getAnntId, id).eq(SysAnnounceSendEntity::getUserId, SecurityUtils.getUserId()));
//        return Result.success();
//    }
//
//    /**
//     * 全部已读
//     */
//    @Operation(summary = "全部已读")
//    @PutMapping(value = "/readAll")
//    public Result<?> readAll() {
//        SysAnnounceSendEntity announcementSend = new SysAnnounceSendEntity();
//        announcementSend.setReadTime(LocalDateTime.now());
//        announcementSend.setReadFlag("1");
//        sysAnnouncementSendService.update(announcementSend, Wrappers.<SysAnnounceSendEntity>lambdaUpdate().eq(SysAnnounceSendEntity::getUserId, SecurityUtils.getUserId()));
//        return Result.success();
//    }
//
//}
