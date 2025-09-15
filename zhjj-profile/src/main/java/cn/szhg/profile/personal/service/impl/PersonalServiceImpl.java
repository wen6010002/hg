package cn.szhg.profile.personal.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.api.minio.service.MinioFacadeService;
import cn.szhg.api.oa.response.data.BusDfljTable;
import cn.szhg.api.oa.response.data.XfProblemInfo;
import cn.szhg.api.oa.service.DfljTableFacadeService;
import cn.szhg.api.oa.service.XfProblemFacadeService;
import cn.szhg.profile.personal.constant.PersonalConstant;
import cn.szhg.profile.personal.infrastructure.mysql.mapper.PersonalMapper;
import cn.szhg.profile.personal.service.PersonalService;
import cn.szhg.profile.personal.vo.personal.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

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

    @Override
    public PersonBasicInfoVO getBasicInfo(String code) {
        PersonBasicInfoVO basicInfo = personalMapper.getBasicInfo(code);
        if(ObjectUtil.isNotNull(basicInfo)){
            String avatarUrl = PersonalConstant.AVATAR_BASE_PATH + code + PersonalConstant.AVATAR_SUFFIX;
            basicInfo.setAvatar(avatarUrl);
        }
        return basicInfo;
    }

    @Override
    public List<WorkUpdateVO> getWorkUpdateInfo(String code) {
        return personalMapper.getWorkUpdateInfo(code);
    }

    @Override
    public List<AssessmentVO> getAssessment(String code) {
        return personalMapper.getAssessment(code);
    }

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

    @Override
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
    @Override
    public List<IntegrityInfoVO> getIntegrityInfo(String code) {
        return personalMapper.getIntegrityInfo(code);
    }

    @Override
    public List<RewardInfoVO> getRewardInfo(String code) {
        return personalMapper.getRewardInfo(code);
    }

    @Override
    public List<OrganizationalVO> organizationalOpinions(String code) {
        List<OrganizationalVO> ans = new ArrayList<>();
        ans.add(new OrganizationalVO("获取党组织评价意见1"));
        ans.add(new OrganizationalVO("获取党组织评价意见2"));
        ans.add(new OrganizationalVO("获取党组织评价意见3"));
        ans.add(new OrganizationalVO("获取党组织评价意见4"));

        return ans;
    }

    @Override
    public List<UnderreportingVO> personNotMatch(String code) {
        return personalMapper.personNotMatch(code);
    }

    @Override
    public EmployeeInfoVO getPersonalInfo(String code) {
        return personalMapper.getPersonalInfo(code);
    }

    @Override
    public List<ResumeVO> getResume(String code) {
        return personalMapper.getResume(code);
    }

    @Override
    public List<FamilyMemberInfoVO> getFamilyMember(String code) {
        return personalMapper.getFamilyMember(code);
    }

    @Override
    public List<EducationRecordVO> getEducation(String code) {
        return personalMapper.getEducation(code);
    }

    @Override
    public ScoreVO getScore(String code) {
        //todo 没有实表
        return new ScoreVO(89, 78, 80, 90, 88, 69);
    }
}
