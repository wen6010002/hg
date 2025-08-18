package cn.szhg.profile.trace.service.impl;

import cn.szhg.profile.politicalPortrait.domain.dto.career.CareerRequestDTO;
import cn.szhg.profile.politicalPortrait.domain.entity.career.EchartOption;
import cn.szhg.profile.politicalPortrait.domain.entity.career.CareerEntity;
import cn.szhg.profile.politicalPortrait.domain.enums.career.CareerEnums;
import cn.szhg.profile.politicalPortrait.service.CareerService;
import cn.szhg.profile.trace.vo.PunishSituationVO;
import cn.szhg.profile.trace.vo.ResumeVO;
import cn.szhg.profile.trace.infrastructure.mysql.mapper.TraceMapper;
import cn.szhg.profile.trace.service.TraceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;


/**
 * 行权痕迹-业务实现
 *
 * @author jinwuang
 */
@RequiredArgsConstructor
@Service
public class TraceServiceImpl implements TraceService {

    private final TraceMapper traceMapper;

    private final CareerService careerService;

    /**
     * 行权痕迹-惩戒情况
     *
     * @param code 关号
     */
    //todo 查询xf_problem表，zhjj_oa数据库，惩戒情况
    @Override
    public PunishSituationVO getPunishStatus(String code) {
//        Integrity data = xfProblemFacadeService.countAllDisciplines(code).getData();
//        PunishSituation punishSituation = new PunishSituation();
//        punishSituation.setParty(data.getParty());
//        punishSituation.setPolitics(data.getPolitics());
//        punishSituation.setOrgHandle(0);
//        punishSituation.setFourForm(0);
//
//        return punishSituation;
        return null;
    }

    /**
     * 行权痕迹-获取个人履历
     *
     * @param code 关号
     */
    @Override
    public List<ResumeVO> getResume(String code) {
        return traceMapper.getResume(code);
    }

    /**
     * 行权痕迹-获取该关员参与的口岸
     *
     * @param code 关号
     */
    @Override
    public List<String> getPortDict(String code) {
        return traceMapper.getPortDict(code);
    }

    /**
     * 根据结果获取行权痕迹柱状图数据
     *
     * @param request 请求参数
     * @return 柱状图数据
     */
    @Override
    public EchartOption<?> queryCareerBarChartDataGroupByResult(CareerRequestDTO request) {
        //根据结果获取
        request.setGroupBy(CareerEnums.RESULT.getValue());
        return careerService.queryCareerBarChartDataGroup(request, CareerEntity::getResult);
    }

    /**
     * 根据角色获取行权痕迹柱状图数据
     *
     * @param request   请求参数
     * @return 柱状图数据
     */
    @Override
    public EchartOption<?> queryCareerBarChartDataGroupByRole(CareerRequestDTO request) {
        //根据角色获取
        request.setGroupBy(CareerEnums.ROLE.getValue());
        return careerService.queryCareerBarChartDataGroup(request, CareerEntity::getRole);
    }

}
