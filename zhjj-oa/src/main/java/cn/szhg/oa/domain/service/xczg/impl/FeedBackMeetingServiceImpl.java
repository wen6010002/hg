package cn.szhg.oa.domain.service.xczg.impl;

import cn.dev33.satoken.stp.SaLoginModel;
import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.api.admin.service.SysDeptFacadeService;
import cn.szhg.api.admin.service.SysUserDeptFacadeService;
import cn.szhg.api.admin.service.SysUserFacadeService;
import cn.szhg.api.minio.service.MinioFacadeService;
import cn.szhg.base.response.SingleResponse;
import cn.szhg.oa.domain.entity.SysProcess;
import cn.szhg.oa.domain.entity.xczg.FeedBackMeeting;
import cn.szhg.oa.domain.entity.xczg.request.FeedBackMeetingQueryPageRequest;
import cn.szhg.oa.domain.enums.common.type.OaModelTypeEnums;
import cn.szhg.oa.domain.enums.common.type.ProcessCheckTypeEnums;
import cn.szhg.oa.domain.enums.common.type.ProcessOperateTypeEnums;
import cn.szhg.oa.domain.enums.xczg.FeedBackMeetingFlagEnums;
import cn.szhg.oa.domain.enums.xczg.XczgTypeEnums;
import cn.szhg.oa.domain.service.common.SysProcessService;
import cn.szhg.oa.domain.service.xczg.FeedBackMeetingService;
import cn.szhg.oa.infrastructure.mysql.mapper.FeedBackMeetingMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FeedBackMeetingServiceImpl extends ServiceImpl<FeedBackMeetingMapper, FeedBackMeeting> implements FeedBackMeetingService {

    private final SysProcessService sysProcessService;

    private final SysUserFacadeService sysUserFacadeService;

    private final SysUserDeptFacadeService sysUserDeptFacadeService;

    private final SysDeptFacadeService sysDeptFacadeService;

    private final MinioFacadeService minioFacadeService;

    @Override
    public void login() {
        String userName = "5317901";
        SingleResponse<UserInfo> userInfoResponse = sysUserFacadeService.getUserInfoByUsername(userName);
        UserInfo userInfo = userInfoResponse.getData();
        System.out.println(userInfo.getUserId());
        System.out.println(userInfo.getUsername());

        //3. 登录
        StpUtil.login(userInfo.getUserId(), new SaLoginModel().setIsLastingCookie(Boolean.FALSE));

        StpUtil.getSession().set(userInfo.getUserId(), userInfo);
    }

    @Override
    public IPage<FeedBackMeeting> queryPageCreate(FeedBackMeetingQueryPageRequest request) {
        Page<FeedBackMeeting> page = new Page<>(request.getCurrentPage(), request.getPageSize());
        LambdaQueryWrapper<FeedBackMeeting> queryWrapper = new LambdaQueryWrapper<>();

        // 获取当前用户id
        String currentUserId = (String) StpUtil.getLoginId();
        // 获取用户名
        UserInfo user = (UserInfo) StpUtil.getSession().get(currentUserId);
        String userName = user.getUsername();

        //查询组织
        queryWrapper.like(StrUtil.isNotBlank(request.getOrganizationName()), FeedBackMeeting::getOrganizationName, request.getOrganizationName());
        // 创建人为当前用户
        queryWrapper.eq(StrUtil.isNotBlank(userName), FeedBackMeeting::getCreateName, userName);
        // 排序
        if (StrUtil.isNotBlank(request.getOrderByColumn())) {
            if (StrUtil.equals(request.getOrderByColumn(), "createTime")) {
                queryWrapper.orderBy(true, request.isAsc(), FeedBackMeeting::getCreateTime);
            }
        }
        // 状态为保存或待修改
        queryWrapper.in(FeedBackMeeting::getStatus, FeedBackMeetingFlagEnums.SAVE.getValue(), FeedBackMeetingFlagEnums.TODO_MODIFY.getValue());

        return baseMapper.selectPage(page, queryWrapper);
    }

    @Override
    public IPage<FeedBackMeeting> queryPageApproval(FeedBackMeetingQueryPageRequest request) {
        Page<FeedBackMeeting> page = new Page<>(request.getCurrentPage(), request.getPageSize());

        // 获取当前用户id
        String currentUserId = (String) StpUtil.getLoginId();

        // 查询流程表中预计审批人id为当前用户id时的mainId
        List<String> mainIds = sysProcessService.listObjs(new LambdaQueryWrapper<SysProcess>()
                .select(SysProcess::getMainId)
                .eq(SysProcess::getMainType,OaModelTypeEnums.FEEDBACK_MEETING.getCode())   // 在主表类型为反馈会议中查询
                .eq(SysProcess::getExpectObjId, currentUserId)
                .eq(SysProcess::getOperateType,ProcessOperateTypeEnums.NOT_OPERATED.getCode()), obj -> (String) obj);

        if (CollUtil.isEmpty(mainIds)) return page;

        LambdaQueryWrapper<FeedBackMeeting> queryWrapper = new LambdaQueryWrapper<>();

        // 查询主表id在mainIds中
        queryWrapper.in(FeedBackMeeting::getId, mainIds);
        // 查询组织
        queryWrapper.like(StrUtil.isNotBlank(request.getOrganizationName()), FeedBackMeeting::getOrganizationName, request.getOrganizationName());

        if (StrUtil.isNotBlank(request.getOrderByColumn())) {
            if (StrUtil.equals(request.getOrderByColumn(), "createTime")) {
                queryWrapper.orderBy(true, request.isAsc(), FeedBackMeeting::getCreateTime);
            }
        }
        // 状态为待审批
        queryWrapper.eq(FeedBackMeeting::getStatus, FeedBackMeetingFlagEnums.TODO_APPROVE_GROUP.getValue());

        return baseMapper.selectPage(page, queryWrapper);
    }

    @Override
    public IPage<FeedBackMeeting> queryPageFind(FeedBackMeetingQueryPageRequest request) {
        Page<FeedBackMeeting> page = new Page<>(request.getCurrentPage(), request.getPageSize());

        // 获取当前用户id
        String currentUserId = (String) StpUtil.getLoginId();
        System.out.println(currentUserId);

        // 查询当前操作对象为当前用户或预期操作对象为当前用户的主表id
        List<String> mainIds = sysProcessService.listObjs(new LambdaQueryWrapper<SysProcess>()
                        .select(SysProcess::getMainId)
                        .and(wrapper -> wrapper
                                .eq(SysProcess::getExpectObjId, currentUserId)
                                .or()
                                .eq(SysProcess::getCurrentObjId, currentUserId)
                        )
                        .eq(SysProcess::getMainType, OaModelTypeEnums.FEEDBACK_MEETING.getCode()),
                obj -> (String) obj
        );

        LambdaQueryWrapper<FeedBackMeeting> queryWrapper = new LambdaQueryWrapper<>();

        //根据条件查询
        queryWrapper.like(StrUtil.isNotBlank(request.getOrganizationName()), FeedBackMeeting::getOrganizationName, request.getOrganizationName());

        queryWrapper.in(FeedBackMeeting::getId,mainIds);

        if (StrUtil.isNotBlank(request.getOrderByColumn())) {
            if (StrUtil.equals(request.getOrderByColumn(), "createTime")) {
                queryWrapper.orderBy(true, request.isAsc(), FeedBackMeeting::getCreateTime);
            }
        }

        return baseMapper.selectPage(page, queryWrapper);
    }

    @Override
    public FeedBackMeeting queryById(String id) {
        // 获取主表信息
        FeedBackMeeting feedBackMeeting = getById(id);

        // 获取预览和下载url
        String previewUrl = minioFacadeService.getPreviewUrl(feedBackMeeting.getMinioFileName(), XczgTypeEnums.BUCKET_NAME, feedBackMeeting.getUrl()).getData();
        String downloadUrl = minioFacadeService.getDownloadUrl(feedBackMeeting.getMinioFileName(),XczgTypeEnums.BUCKET_NAME, feedBackMeeting.getUrl()).getData();

        feedBackMeeting.setPreviewUrl(previewUrl);
        feedBackMeeting.setDownloadUrl(downloadUrl);

        return feedBackMeeting;
    }

    @Override
    public List<SysProcess> queryProcessById(String mainId) {
        return sysProcessService.getListByMainId(mainId);
    }

    @Override
    public Boolean deleteById(String id) {
        return removeById(id) && sysProcessService.remove(new LambdaQueryWrapper<SysProcess>().eq(SysProcess::getMainId, id));
    }

    @Override
    public Boolean createOnlySave(FeedBackMeeting feedBackMeeting) {
        // 设置状态
        feedBackMeeting.setStatus(FeedBackMeetingFlagEnums.SAVE.getValue());

        //设置创建人
        String userId = (String) StpUtil.getLoginId();
        UserInfo user = (UserInfo) StpUtil.getSession().get(userId);
        feedBackMeeting.setCreateName(user.getUsername());
        feedBackMeeting.setCreateBy(userId);

        //insert到会议表中
        baseMapper.insert(feedBackMeeting);

        if (StrUtil.isNotBlank(feedBackMeeting.getId())) {
            //添加到流程表
            sysProcessService.saveDraft(feedBackMeeting.getId(), OaModelTypeEnums.FEEDBACK_MEETING, userId,
                    null, null, null);
            return true;
        }
        return false;
    }

    @Override
    public Boolean createAndSubmit(FeedBackMeeting feedBackMeeting, String checkManId, String checkManName, String checkManDeptId) {
        // 设置状态
        feedBackMeeting.setStatus(FeedBackMeetingFlagEnums.SAVE.getValue());

        //设置创建人
        String userId = (String) StpUtil.getLoginId();
        UserInfo user = (UserInfo) StpUtil.getSession().get(userId);
        feedBackMeeting.setCreateName(user.getUsername());
        feedBackMeeting.setCreateBy(userId);

        //insert到会议表中
        baseMapper.insert(feedBackMeeting);

        //获取主表id
        if (StrUtil.isNotBlank(feedBackMeeting.getId())) {
            //生成保存操作的流程记录
            SysProcess saveProcess = sysProcessService.saveDraft(feedBackMeeting.getId(), OaModelTypeEnums.FEEDBACK_MEETING, userId,
                    null, null, null);
            //生成提交操作的流程记录
            SysProcess submitProcess = sysProcessService.submit(saveProcess.getId(), checkManDeptId, OaModelTypeEnums.FEEDBACK_MEETING,
                    null, null, null);

            //生成待科长审批操作流程记录
            sysProcessService.generateTodoProcess(submitProcess.getId(), checkManDeptId, checkManId,
                    checkManName, ProcessCheckTypeEnums.PERSON, FeedBackMeetingFlagEnums.SAVE.getValue(),
                    FeedBackMeetingFlagEnums.TODO_APPROVE_GROUP.getValue(), saveProcess.getStageCreatorId());

            //更新当前会议状态为待审批
            feedBackMeeting.setStatus(FeedBackMeetingFlagEnums.TODO_APPROVE_GROUP.getValue());
            return updateById(feedBackMeeting);
        }
        return false;
    }

    @Override
    public Boolean updateOnlySave(FeedBackMeeting feedBackMeeting) {
        return updateById(feedBackMeeting);
    }

    @Override
    public Boolean updateAndSubmit(FeedBackMeeting feedBackMeeting, String checkManId, String checkManName, String checkManDeptId) {

        // 根据主表id查询流程信息id
        String saveId = sysProcessService.getRecentProcess(feedBackMeeting.getId(), null).getId();
        // 生成提交操作的流程信息
        SysProcess submitProcess = sysProcessService.submit(saveId, checkManDeptId, OaModelTypeEnums.FEEDBACK_MEETING,
                null, null, null);
        // 生成待科长审批操作流程信息记录
        sysProcessService.generateTodoProcess(submitProcess.getId(), checkManDeptId, checkManId,
                checkManName, ProcessCheckTypeEnums.PERSON, feedBackMeeting.getStatus(),
                FeedBackMeetingFlagEnums.TODO_APPROVE_GROUP.getValue(), submitProcess.getStageCreatorId());

        //更新当前会议状态为待审批
        feedBackMeeting.setStatus(FeedBackMeetingFlagEnums.TODO_APPROVE_GROUP.getValue());
        return updateById(feedBackMeeting);
    }

    @Override
    @Transactional
    public Boolean submitCheck(FeedBackMeeting feedBackMeeting) {
        String userId = (String) StpUtil.getLoginId();
        UserInfo user = (UserInfo) StpUtil.getSession().get(userId);

        //获取最新的一条流程
        SysProcess latestProcess = sysProcessService.getRecentProcess(feedBackMeeting.getId(), null);
        if (StrUtil.equals(feedBackMeeting.getResult(), ProcessOperateTypeEnums.AGREE.getLabel())) {
            // 审批
            SysProcess checkProcess = sysProcessService.check(
                    latestProcess.getId(),
                    userId,
                    user.getUsername(),
                    ProcessOperateTypeEnums.AGREE,
                    feedBackMeeting.getResult(),
                    feedBackMeeting.getOpinion(),
                    null,
                    FeedBackMeetingFlagEnums.FINISH.getValue(),
                    '[' + user.getUsername() + ']' + user.getRealname() + "审批通过",
                    null, null, null);
            // 办结
            SysProcess completeProcess = sysProcessService.completeProcess(feedBackMeeting.getStatus(),
                    FeedBackMeetingFlagEnums.FINISH.getValue(), checkProcess.getId());
            // 更新审批流程的下一个流程Id
            checkProcess.setNextId(completeProcess.getId());
            sysProcessService.updateById(checkProcess);

            // 更新主表状态
            feedBackMeeting.setStatus(FeedBackMeetingFlagEnums.FINISH.getValue());
            return updateById(feedBackMeeting);

        } else if (StrUtil.equals(feedBackMeeting.getResult(), ProcessOperateTypeEnums.DISAGREE.getLabel())) {
            // 审批
            SysProcess checkProcess = sysProcessService.check(
                    latestProcess.getId(),
                    userId, user.getUsername(),
                    ProcessOperateTypeEnums.DISAGREE,
                    feedBackMeeting.getResult(),
                    feedBackMeeting.getOpinion(),
                    null,
                    FeedBackMeetingFlagEnums.TODO_MODIFY.getValue(),
                    user.getUsername() + "审批不通过",
                    null, null, null);

            // 获取最近一条提交流程信息
            SysProcess recentProcess = sysProcessService.getById(latestProcess.getPreId());
            // 新增待修改流程记录
            String createId = sysUserFacadeService.getUserInfoByUserId(recentProcess.getCurrentObjId()).getData().getUserId();
            SysProcess modifyProcess = sysProcessService.toModifyProcess(latestProcess.getId(), createId, feedBackMeeting.getCreateName(),
                    FeedBackMeetingFlagEnums.TODO_MODIFY.getValue());

            // 更新审批流程的下一个流程Id
            checkProcess.setNextId(modifyProcess.getId());
            sysProcessService.updateById(checkProcess);

            //更新主表状态
            feedBackMeeting.setStatus(FeedBackMeetingFlagEnums.TODO_MODIFY.getValue());
            return updateById(feedBackMeeting);
        }


        return false;
    }

    @Override
    public Boolean checkWithdraw(String id) {
        return sysProcessService.checkWithdraw(id);
    }

    @Override
    public Boolean withdrawSubmit(String id) {
        if (!checkWithdraw(id)) return false;
        // 撤回
        SysProcess recentProcess = sysProcessService.getRecentProcess(id, null);
        sysProcessService.revokeCheck(recentProcess.getStageCreatorId(), id);

        // 恢复主表状态
        FeedBackMeeting feedBackMeeting = getById(id);
        feedBackMeeting.setStatus(recentProcess.getOperateBeforeMainStatus());

        return updateById(feedBackMeeting);
    }


}
