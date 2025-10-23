package cn.szhg.oa.domain.service.jdgz.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.api.admin.service.SysUserFacadeService;
import cn.szhg.oa.domain.entity.SysProcess;
import cn.szhg.oa.domain.entity.jdgz.JdgzydLabel;
import cn.szhg.oa.domain.entity.jdgz.request.JdgzCheckRequest;
import cn.szhg.oa.domain.entity.jdgz.request.JdgzydPageRequest;
import cn.szhg.oa.domain.enums.common.type.OaModelTypeEnums;
import cn.szhg.oa.domain.enums.common.type.ProcessCheckTypeEnums;
import cn.szhg.oa.domain.enums.common.type.ProcessOperateTypeEnums;
import cn.szhg.oa.domain.enums.jdgz.status.JdgzydStatusEnums;
import cn.szhg.oa.domain.enums.jdgz.type.JdgzTypeEnums;
import cn.szhg.oa.domain.enums.jdgz.type.JdgzydTypeEnums;
import cn.szhg.oa.domain.service.common.SysProcessService;
import cn.szhg.oa.domain.service.jdgz.JdgzKeyPointService;
import cn.szhg.oa.domain.vo.jdgz.JdgzydVO;
import cn.szhg.oa.infrastructure.mysql.mapper.JdgzydLabelMapper;
import cn.szhg.oa.util.UserInfoUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class JdgzKeyPointServiceImpl extends ServiceImpl<JdgzydLabelMapper, JdgzydLabel> implements JdgzKeyPointService {

    private final JdgzydLabelMapper jdgzydLabelMapper;

    private final SysProcessService sysProcessService;

    private final SysUserFacadeService sysUserFacadeService;

    @Override
    public Page<JdgzydVO> pageQueryCreate(JdgzydPageRequest request) {

        Page<JdgzydVO> page = new Page<>(request.getCurrentPage(), request.getPageSize());

        // 获取当前用户id
        String currentUserId = (String) StpUtil.getLoginId();

        // 查询当前主表状态为保存或已退回待修改
        List<String> statusList = new ArrayList<>();
        statusList.add(JdgzydStatusEnums.SAVE.getCode());
        statusList.add(JdgzydStatusEnums.RETURNED.getCode());

        return jdgzydLabelMapper.pageQueryWithSecondLabel(page,request,statusList,currentUserId,null);
    }

    @Override
    public Page<JdgzydVO> pageQueryTodo(JdgzydPageRequest request) {
        Page<JdgzydVO> page = new Page<>(request.getCurrentPage(),request.getPageSize());

        // 获取当前用户信息
        String currentUserId = (String) StpUtil.getLoginId();
        // 查询预期操作对象为当前用户的主表id
        List<String> mainIds = sysProcessService.listObjs(new LambdaQueryWrapper<SysProcess>()
                        .select(SysProcess::getMainId)
                        .eq(SysProcess::getExpectObjId, currentUserId)
                        .eq(SysProcess::getMainId, JdgzTypeEnums.JDGZYD.getCode()),
                obj -> (String) obj
        );

        // 查询当前主表状态为保存或已退回待修改
        List<String> statusList = new ArrayList<>();
        statusList.add(JdgzydStatusEnums.TODO_APPROVE_JC_YK.getCode());

        return jdgzydLabelMapper.pageQueryWithSecondLabel(page,request,statusList,null,mainIds);
    }

    @Override
    public Page<JdgzydVO> pageQuerySummary(JdgzydPageRequest request) {
        Page<JdgzydVO> page = new Page<>(request.getCurrentPage(),request.getPageSize());

        // 获取当前用户信息
        String currentUserId = (String) StpUtil.getLoginId();

        // 查询当前操作对象为当前用户或预期操作对象为当前用户的主表id
        List<String> mainIds = sysProcessService.listObjs(new LambdaQueryWrapper<SysProcess>()
                        .select(SysProcess::getMainId)
                        .eq(SysProcess::getExpectObjId, currentUserId)
                        .or()
                        .eq(SysProcess::getCurrentObjId,currentUserId)
                        .eq(SysProcess::getMainId, JdgzTypeEnums.JDGZYD.getCode()),
                obj -> (String) obj
        );

        return jdgzydLabelMapper.pageQueryWithSecondLabel(page,request,null,null,mainIds);
    }

    @Override
    public JdgzydVO queryById(String id) {
        return jdgzydLabelMapper.queryByIdWithSecondLabel(id);
    }

    @Override
    public List<SysProcess> queryProcessById(String mainId) {
        return sysProcessService.getListByMainId(mainId);
    }

    @Transactional
    public Boolean deleteById(String id) {
        // 删除一级标签
        removeById(id);

        // 删除与一级标签关联的二级标签
        remove(new LambdaQueryWrapper<JdgzydLabel>().eq(JdgzydLabel::getParentId,id));

        // 删除流程表记录
        sysProcessService.remove(new LambdaQueryWrapper<SysProcess>().eq(SysProcess::getMainId, id));
        return true;
    }

    @Transactional
    public Boolean createOnlySave(JdgzydLabel jdgzydLabel) {

        // 获取当前用户id
        String userId = (String)StpUtil.getLoginId();
        // 获取当前用户信息
        UserInfo user = (UserInfo)StpUtil.getSession().get(userId);
        // 设置创建人
        jdgzydLabel.setCreateBy(userId);
        jdgzydLabel.setCreateName(UserInfoUtil.formatUserName(user.getUsername(),user.getRealname()));
        // 设置状态
        jdgzydLabel.setStatus(JdgzydStatusEnums.SAVE.getValue());
        // 生成一级标签记录
        jdgzydLabel.setType(JdgzydTypeEnums.FIRST.getCode());
        save(jdgzydLabel);

        // 保存一级标签记录id作为二级标签记录的父id
        String firstId = jdgzydLabel.getId();

        if(StrUtil.isNotBlank(firstId)) {
            // 生成二级标签记录
            List<String> names = jdgzydLabel.getSecondNames();
            List<String> descriptions = jdgzydLabel.getSecondDescription();

            // 批处理
            List<JdgzydLabel> labels = generateSecond(names, descriptions, firstId,jdgzydLabel.getCreateBy());
            saveBatch(labels);

            // 生成流程表待提交记录 一级标签记录作为主表id
            sysProcessService.saveDraft(firstId, OaModelTypeEnums.JDGZYD,userId,
                    null,null,null);
            return true;
        }
        return false;
    }

    @Transactional
    public Boolean createAndSubmit(JdgzydLabel jdgzydLabel, String checkManId, String checkManName, String checkManDeptId) {

        // 获取当前用户id
        String userId = (String)StpUtil.getLoginId();
        // 获取当前用户信息
        UserInfo user = (UserInfo)StpUtil.getSession().get(userId);
        // 设置创建人
        jdgzydLabel.setCreateBy(userId);
        jdgzydLabel.setCreateName(UserInfoUtil.formatUserName(user.getUsername(),user.getRealname()));
        // 设置状态
        jdgzydLabel.setStatus(JdgzydStatusEnums.SAVE.getValue());
        // 生成一级标签记录
        jdgzydLabel.setType(JdgzydTypeEnums.FIRST.getCode());
        save(jdgzydLabel);

        // 保存一级标签记录id作为二级标签记录的父id
        String firstId = jdgzydLabel.getId();

        if(StrUtil.isNotBlank(firstId)) {
            // 生成二级标签记录
            List<String> names = jdgzydLabel.getSecondNames();
            List<String> descriptions = jdgzydLabel.getSecondDescription();

            // 批处理
            List<JdgzydLabel> labels = generateSecond(names, descriptions, firstId, jdgzydLabel.getCreateBy());
            saveBatch(labels);

            // 生成流程表待提交记录 一级标签记录作为主表id
            SysProcess saveProcess = sysProcessService.saveDraft(firstId, OaModelTypeEnums.JDGZYD, userId,
                    null, null, null);

            // 生成提交流程记录
            SysProcess submitProcess = sysProcessService.submit(saveProcess.getId(), checkManId, OaModelTypeEnums.JDGZYD,
                    null, null, null);

            sysProcessService.generateTodoProcess(submitProcess.getId(),checkManDeptId,checkManId,checkManName,
                    ProcessCheckTypeEnums.PERSON, jdgzydLabel.getStatus(),
                    JdgzydStatusEnums.TODO_APPROVE_JC_YK.getValue(),userId );

            // 更新主表状态
            jdgzydLabel.setStatus(JdgzydStatusEnums.TODO_APPROVE_JC_YK.getValue());
            return updateById(jdgzydLabel);
        }
        return false;
    }

    @Override
    @Transactional
    public Boolean updateOnlySave(JdgzydLabel jdgzydLabel) {
        // 更新一级标签
        updateById(jdgzydLabel);

        // 删除与一级标签关联的二级标签
        String id = jdgzydLabel.getId();
        remove(new LambdaQueryWrapper<JdgzydLabel>().eq(JdgzydLabel::getParentId,id));

        // 新增二级标签
        List<String> names = jdgzydLabel.getSecondNames();
        List<String> descriptions = jdgzydLabel.getSecondDescription();
        // 批处理
        List<JdgzydLabel> labels = generateSecond(names, descriptions, id,jdgzydLabel.getCreateBy());
        saveBatch(labels);

        return true;
    }

    @Override
    @Transactional
    public Boolean updateAndSubmit(JdgzydLabel jdgzydLabel, String checkManId, String checkManName, String checkManDeptId) {
        // 更新一级标签
        updateById(jdgzydLabel);

        // 删除与一级标签关联的二级标签
        String id = jdgzydLabel.getId();
        remove(new LambdaQueryWrapper<JdgzydLabel>().eq(JdgzydLabel::getParentId,id));

        // 新增二级标签
        List<String> names = jdgzydLabel.getSecondNames();
        List<String> descriptions = jdgzydLabel.getSecondDescription();
        // 批处理
        List<JdgzydLabel> labels = generateSecond(names, descriptions, id,jdgzydLabel.getCreateBy());
        saveBatch(labels);

        // 获取用户id
        String userId = (String) StpUtil.getLoginId();
        // 获取最近一条流程记录
        SysProcess recentProcess = sysProcessService.getRecentProcess(id, userId);

        // 生成提交流程记录
        SysProcess submitProcess = sysProcessService.submit(recentProcess.getId(), checkManId, OaModelTypeEnums.JDGZYD,
                null, null, null);

        // 生成待办流程
        sysProcessService.generateTodoProcess(submitProcess.getId(),checkManDeptId,checkManId,checkManName,
                ProcessCheckTypeEnums.PERSON,jdgzydLabel.getStatus(),
                JdgzydStatusEnums.TODO_APPROVE_JC_YK.getValue(),userId );

        // 更新主表状态
        jdgzydLabel.setStatus(JdgzydStatusEnums.TODO_APPROVE_JC_YK.getValue());
        return updateById(jdgzydLabel);
    }

    @Override
    public Boolean submitCheck(JdgzCheckRequest request) {
        // 获取当前用户id
        String userId = (String) StpUtil.getLoginId();
        // 获取用户信息
        UserInfo user = (UserInfo) StpUtil.getSession().get(userId);

        // 获取最新待办记录
        SysProcess recentProcess = sysProcessService.getRecentProcess(request.getMainId(), null);
        // 获取主表信息
        JdgzydLabel jdgzydLabel = getById(request.getMainId());

        // 审批通过
        if(StrUtil.equals(request.getResult(), ProcessOperateTypeEnums.AGREE.getLabel())){
            // 审批
            SysProcess checkProcess = sysProcessService.check(
                    recentProcess.getId(),
                    userId,
                    user.getUsername(),
                    ProcessOperateTypeEnums.AGREE,
                    request.getResult(),
                    request.getRemarks(),
                    null,
                    JdgzydStatusEnums.FINISH.getValue(),
                    '[' + user.getUsername() + ']' + user.getRealname() + "审批通过",
                    null, null, null);
            // 办结
            SysProcess completeProcess = sysProcessService.completeProcess(JdgzydStatusEnums.TODO_APPROVE_JC_YK.getValue(), JdgzydStatusEnums.FINISH.getValue(), checkProcess.getId());

            // 更新审批流程的下一个流程id信息
            checkProcess.setNextId(completeProcess.getId());
            sysProcessService.updateById(checkProcess);
            // 更新主表状态
            jdgzydLabel.setStatus(JdgzydStatusEnums.FINISH.getValue());
        }
        else if(StrUtil.equals(request.getResult(),ProcessOperateTypeEnums.DISAGREE.getLabel())){
            // 审批不通过

            // 生成审批流程
            SysProcess checkProcess = sysProcessService.check(
                    recentProcess.getId(),
                    userId,
                    user.getUsername(),
                    ProcessOperateTypeEnums.DISAGREE,
                    request.getResult(),
                    request.getRemarks(),
                    null,
                    JdgzydStatusEnums.RETURNED.getValue(),
                    '[' + user.getUsername() + ']' + user.getRealname() + "审批不通过",
                    null, null, null);

            // 获取创建人信息
            String stageCreatorId = recentProcess.getStageCreatorId();
            UserInfo userInfo = sysUserFacadeService.getUserInfoByUserId(stageCreatorId).getData();
            String name = StrUtil.format(userInfo.getUsername() + userInfo.getRealname());

            // 生成待修改流程
            SysProcess modifyProcess = sysProcessService.toModifyProcess(
                    checkProcess.getId(),
                    checkProcess.getStageCreatorId(),
                    name,
                    JdgzydStatusEnums.RETURNED.getValue()
            );

            // 更新审批流程的下一个流程id
            checkProcess.setNextId(modifyProcess.getId());

            // 更新主表状态
            jdgzydLabel.setStatus(JdgzydStatusEnums.RETURNED.getValue());
        }
        return updateById(jdgzydLabel);
    }

    @Override
    public Boolean checkWithdraw(String id) {
        return sysProcessService.checkWithdraw(id);
    }

    @Override
    public Boolean withdrawSubmit(String id) {
        if(!checkWithdraw(id)) return false;
        // 撤回
        SysProcess recentProcess = sysProcessService.getRecentProcess(id,null);
        sysProcessService.revokeCheck(recentProcess.getStageCreatorId(),id);

        // 恢复主表状态
        JdgzydLabel jdgzydLabel = getById(id);
        jdgzydLabel.setStatus(recentProcess.getOperateBeforeMainStatus());

        return updateById(jdgzydLabel);
    }


    /**
     * 生成二级标签记录
     * @param names 二级标签名称列表
     * @param descriptions 二级标签描述
     * @param parentId 一级标签id
     * @return 二级标签列表
     */
    private List<JdgzydLabel> generateSecond(List<String> names,List<String> descriptions,String parentId,String creatBy) {
        List<JdgzydLabel> labels = new ArrayList<>();
        if(CollUtil.isNotEmpty(names)){
            for(int i = 0;i < names.size();i++) {
                JdgzydLabel second = new JdgzydLabel();
                second.setName(names.get(i));
                second.setDescription(descriptions.get(i));
                second.setType(JdgzydTypeEnums.SECOND.getCode());
                second.setParentId(parentId);
                second.setSort(i+1);
                second.setCreateBy(creatBy);
                labels.add(second);
            }
        }
        return labels;
    }
}
