package cn.szhg.profile.domain.service.personal.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.api.minio.service.MinioFacadeService;
import cn.szhg.api.oa.response.data.BusDfljTable;
import cn.szhg.api.oa.response.data.XfProblemInfo;
import cn.szhg.api.oa.service.DfljTableFacadeService;
import cn.szhg.api.oa.service.XfProblemFacadeService;
import cn.szhg.profile.domain.constant.personal.PersonalConstant;

import static cn.szhg.profile.domain.constant.personal.PersonalConstant.*;
import cn.szhg.profile.infrastructure.mysql.mapper.PersonalMapper;
import cn.szhg.profile.domain.service.personal.PersonalService;
import cn.szhg.profile.vo.personal.personal.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * 数字画像-业务实现
 *
 * @author jinwuang
 */
@RequiredArgsConstructor
@Service
public class PersonalServiceImpl implements PersonalService {

    private final XfProblemFacadeService xfProblemFacadeService;

    private final DfljTableFacadeService dfljTableFacadeService;

    private final PersonalMapper personalMapper;

    private final MinioFacadeService minioFacadeService;

    /**
     * 获取个人基本信息
     * 包含姓名、职务、头像等基本信息
     *
     * @param code 关员编号
     * @return 个人基本信息对象，包含头像路径
     */
    @Override
    public PersonBasicInfoVO getBasicInfo(String code) {
        PersonBasicInfoVO basicInfo = personalMapper.getBasicInfo(code);
        if(ObjectUtil.isNotNull(basicInfo)){
            String avatarUrl = PersonalConstant.AVATAR_BASE_PATH + code + PersonalConstant.AVATAR_SUFFIX;
            basicInfo.setAvatar(avatarUrl);
        }
        return basicInfo;
    }

    /**
     * 获取职务变动信息
     *
     * @param code 关员编号
     * @return 职务变动列表
     */
    @Override
    public List<WorkUpdateVO> getWorkUpdateInfo(String code) {
        return personalMapper.getWorkUpdateInfo(code);
    }

    /**
     * 获取考核情况
     *
     * @param code 关员编号
     * @return 考核情况列表
     */
    @Override
    public List<AssessmentVO> getAssessment(String code) {
        return personalMapper.getAssessment(code);
    }

    /**
     * 获取问题线索摘要数据
     * 通过RPC获取问题数据并进行日期格式化处理
     *
     * @param code 关员编号
     * @return 问题线索信息列表
     */
    @Override
    public List<ProblemMainDataVO> getProblemMainData(String code) {
        List<XfProblemInfo> list = xfProblemFacadeService.getList(code).getDatas();
        List<ProblemMainDataVO> ans = new ArrayList<>();
        for (XfProblemInfo problem : list) {
            ProblemMainDataVO problemMainData = new ProblemMainDataVO();
            if(StrUtil.isNotBlank(problem.getHandTime())){
                problemMainData.setProblemDate(DateUtil.format(DateUtil.parse(problem.getHandTime()), PersonalConstant.LOCAL_DATE_FORMAT));
            }
            else if(StrUtil.isNotBlank(problem.getCreateDate())){
                problemMainData.setProblemDate(DateUtil.format(DateUtil.parse(problem.getCreateDate()), PersonalConstant.LOCAL_DATE_FORMAT));
            }
            problemMainData.setProblemType(problem.getProblemType());
            problemMainData.setProblemDetail(problem.getProblemDesc());
            ans.add(problemMainData);
        }
        return ans;
    }

    /**
     * 获取党廉意见回复情况数据
     * 包含文件预览和下载链接
     *
     * @param code 关员编号
     * @return 党廉意见数据列表
     */
    @Override
    @Transactional(readOnly = true)
    public List<BusDfljTableVO> getDflzData(String code) {
        List<BusDfljTable> data = dfljTableFacadeService.getDataByCodeAndStatus(code, PersonalConstant.STATUS_FINISH).getDatas();
        List<BusDfljTableVO> ans = new ArrayList<>();
        for(BusDfljTable busDfljTable : data){
            BusDfljTableVO busDfljTableVO = new BusDfljTableVO();
            busDfljTableVO.setDate(busDfljTable.getDate());
            busDfljTableVO.setContent(busDfljTable.getContent());
            busDfljTableVO.setPreviewPath(minioFacadeService.getPreviewUrl(busDfljTable.getProfilePath(), busDfljTable.getBucket(), busDfljTable.getDate().getYear() + "/").getData());
            busDfljTableVO.setDownloadPath(minioFacadeService.getDownloadUrl(busDfljTable.getProfilePath(), busDfljTable.getBucket(), busDfljTable.getDate().getYear() + "/").getData());
            ans.add(busDfljTableVO);
        }
        return ans;
    }
    /**
     * 获取诚信档案信息
     *
     * @param code 关员编号
     * @return 诚信档案信息列表
     */
    @Override
    public List<IntegrityInfoVO> getIntegrityInfo(String code) {
        return personalMapper.getIntegrityInfo(code);
    }

    /**
     * 获取荣誉情况信息
     *
     * @param code 关员编号
     * @return 荣誉情况列表
     */
    @Override
    public List<RewardInfoVO> getRewardInfo(String code) {
        return personalMapper.getRewardInfo(code);
    }

    /**
     * 获取党组织和派驻纪检组评价意见
     * 注意：当前为测试数据，需要根据实际业务更改
     *
     * @param code 关员编号
     * @return 组织意见列表
     * @deprecated 当前返回硬编码数据，需要替换为实际业务逻辑
     */
    @Override
    public List<OrganizationalVO> organizationalOpinions(String code) {
        // TODO: 实现真实的业务逻辑，当前返回占位数据
        List<OrganizationalVO> ans = new ArrayList<>();
        for (int i = 1; i <= ORGANIZATIONAL_OPINIONS_COUNT; i++) {
            ans.add(new OrganizationalVO("获取党组织评价意见" + i));
        }
        return ans;
    }

    /**
     * 获取个人事项申报不符情况
     *
     * @param code 关员编号
     * @return 不符情况列表
     */
    @Override
    public List<UnderreportingVO> personNotMatch(String code) {
        return personalMapper.personNotMatch(code);
    }

    /**
     * 获取个人详细信息
     *
     * @param code 关员编号
     * @return 个人详细信息
     */
    @Override
    public EmployeeInfoVO getPersonalInfo(String code) {
        return personalMapper.getPersonalInfo(code);
    }

    /**
     * 获取个人履历信息
     *
     * @param code 关员编号
     * @return 个人履历列表
     */
    @Override
    public List<ResumeVO> getResume(String code) {
        return personalMapper.getResume(code);
    }

    /**
     * 获取家庭成员信息
     *
     * @param code 关员编号
     * @return 家庭成员信息列表
     */
    @Override
    public List<FamilyMemberInfoVO> getFamilyMember(String code) {
        return personalMapper.getFamilyMember(code);
    }

    /**
     * 获取学历情况信息
     *
     * @param code 关员编号
     * @return 学历信息列表
     */
    @Override
    public List<EducationRecordVO> getEducation(String code) {
        return personalMapper.getEducation(code);
    }

    /**
     * 获取评分信息
     * 注意：当前返回模拟数据，因为没有实表
     *
     * @param code 关员编号
     * @return 评分信息
     * @deprecated 当前返回模拟数据，需要根据实际业务更改
     */
    @Override
    public ScoreVO getScore(String code) {
        // TODO: 没有实表，当前返回默认评分数据
        return new ScoreVO(
                DEFAULT_SCORE_PARTY_CONDUCT,
                DEFAULT_SCORE_WORK_ABILITY,
                DEFAULT_SCORE_DUTY_PERFORMANCE,
                DEFAULT_SCORE_TEAMWORK,
                DEFAULT_SCORE_INNOVATION,
                DEFAULT_SCORE_PUBLIC_EVALUATION
        );
    }
}
