package cn.szhg.smartbrain.modeling.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.szhg.api.admin.service.SysUserFacadeService;
import cn.szhg.api.customsbusiness.domain.entity.PassengerIeUnique;
import cn.szhg.api.customsbusiness.domain.entity.convertor.TravelDetailConvertor;
import cn.szhg.api.customsbusiness.dto.travel.TravelHallDetailDto;
import cn.szhg.api.customsbusiness.service.TravelFacadeService;
import cn.szhg.api.customsbusiness.vo.search.SearchTrajectoryDetailVo;
import cn.szhg.api.customsbusiness.vo.travel.TravelHallDetailVo;
import cn.szhg.smartbrain.modeling.dto.travel.TravelHallRequestDto;
import cn.szhg.smartbrain.modeling.entity.AllCluesEntity;
import cn.szhg.smartbrain.modeling.entity.enums.ParamsType;
import cn.szhg.smartbrain.modeling.entity.travel.TravelHallEntity;
import cn.szhg.smartbrain.modeling.entity.utils.ActiveListByCodeUtils;
import cn.szhg.smartbrain.modeling.entity.utils.AssignValuesBasedOnTimeUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.TravelHallMapper;
import cn.szhg.smartbrain.modeling.service.TravelHallService;
import cn.szhg.smartbrain.modeling.vo.DataTopVo;
import cn.szhg.smartbrain.modeling.vo.travel.TravelHallVo;
import cn.szhg.smartbrain.modeling.vo.travel.overview.PeerPersonVo;
import cn.szhg.smartbrain.modeling.vo.travel.overview.PeerRelationshipVo;
import cn.szhg.smartbrain.modeling.vo.travel.overview.TravelHallSplashedVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;


@Service
@Slf4j
@RequiredArgsConstructor
public class TravelHallServiceImpl implements TravelHallService {

    private final TravelHallMapper travelHallMapper;
    private final TravelFacadeService travelFacadeService;
    private final ActiveListByCodeUtils activeListByCodeUtils;
    private final SysUserFacadeService sysUserFacadeService;


    @Override
    public Page<TravelHallVo> queryTravelHall(Page<TravelHallRequestDto> page, TravelHallRequestDto travelHallRequestDto) {
        List<String> customsCodeList = activeListByCodeUtils.getCustomsAuth();
        List<String> activeList = activeListByCodeUtils.getActiveListByCode(travelHallRequestDto.getActive());
        if (CollUtil.isNotEmpty(activeList)){
            return travelHallMapper.queryTravelHallOther(page,travelHallRequestDto,activeList,customsCodeList);
        }else {
            return travelHallMapper.queryTravelHall(page, travelHallRequestDto,customsCodeList);
        }
    }

    @Override
    public DataTopVo getTravelHallTop() {
        DataTopVo dataTopVoNew = new DataTopVo();
        try {
            dataTopVoNew.setHandleNum(travelHallMapper.selectCount(
                    new LambdaQueryWrapper<TravelHallEntity>()
                            .eq(TravelHallEntity::getActive, 1)
            ));
            dataTopVoNew.setCustomsNum(travelHallMapper.selectCustomsNum());
            dataTopVoNew.setPersonNum(sysUserFacadeService.getCoveredPeopleNumber().getData());

            return dataTopVoNew;
        } catch (Exception e) {
            log.error("查询统计失败：{}", e.getMessage());
            throw new RuntimeException("查询统计失败：" + e.getMessage());
        }
    }

    @Override
    public AllCluesEntity createHallEntity(String modelCode, String problemId, String operateReason, LocalDateTime handleTime, String handlePerson) {
        TravelHallEntity travelHallEntity = travelHallMapper.selectById(problemId);

        AllCluesEntity allCluesEntityNew = new AllCluesEntity(travelHallEntity.getCustomsCode(),travelHallEntity.getActive(),modelCode, problemId, operateReason, handleTime, handlePerson);

        allCluesEntityNew.setEntityName(travelHallEntity.getMembers());
        allCluesEntityNew.setEntityType(ParamsType.PASSENGER_GANG.getCode());
        allCluesEntityNew.setAscription(travelHallEntity.getDutyDept());
        allCluesEntityNew.setStartTime(travelHallEntity.getStartTime());
        allCluesEntityNew.setEndTime(travelHallEntity.getEndTime());

        return allCluesEntityNew;
    }

    @Override
    public List<TravelHallDetailVo> queryTravelHallDetail(TravelHallDetailDto travelHallDetailDto) {
        return travelFacadeService.selectTravelHall(travelHallDetailDto).getDatas();
    }

    @Override
    public TravelHallSplashedVo queryTravelDrivewaySplashed(TravelHallDetailDto travelHallDetailDto) {
        List<PassengerIeUnique> passengerIeUniques = travelFacadeService.selectTravelHallInspection(travelHallDetailDto).getDatas();
        if (CollUtil.isNotEmpty(passengerIeUniques)) {
            List<SearchTrajectoryDetailVo> travelHallDetails = TravelDetailConvertor.INSTANCE.mapCheckSearchTrajectoryDetailToVo(passengerIeUniques);

            /* 按照旅客通关时间进行分配*/
            for (SearchTrajectoryDetailVo vo : travelHallDetails) {
                vo.setScatterTime(vo.getPassTime());
                vo.setScatterYaxis(vo.getCustomsName()+"-"+vo.getDutyDept());
            }

            /* 封装返回结果*/
            TravelHallSplashedVo travelHallSplashedVos = new TravelHallSplashedVo();
            travelHallSplashedVos.setDetailTimes(AssignValuesBasedOnTimeUtils.assignValuesBasedOnTimeHall(travelHallDetails));
            travelHallSplashedVos.setStartTime(travelHallDetailDto.getStartTime());
            travelHallSplashedVos.setEndTime(travelHallDetailDto.getEndTime());
            return travelHallSplashedVos;
        } else {
            log.info("查询数据为空！");
            return new TravelHallSplashedVo();
        }
    }

    @Override
    public List<PeerRelationshipVo> queryPeerRelationship(TravelHallDetailDto travelHallDetailDto) {
        List<PassengerIeUnique> passengerIeUniques = travelFacadeService.selectTravelHallInspection(travelHallDetailDto).getDatas();
        if (CollUtil.isNotEmpty(passengerIeUniques)) {
            List<SearchTrajectoryDetailVo> travelHallDetails = TravelDetailConvertor.INSTANCE.mapCheckSearchTrajectoryDetailToVo(passengerIeUniques);
            // 解析目标成员
            String membersStr = travelHallDetailDto.getMembers();
            if (StrUtil.isBlank(membersStr)) {
                return new ArrayList<>();
            }

            Set<String> targetMembers = Arrays.stream(membersStr.split(","))
                    .map(String::trim)
                    .filter(StrUtil::isNotBlank)
                    .collect(Collectors.toSet());

            // 按成员分类，收集每个人的通行时间列表
            Map<String, List<LocalDateTime>> memberTimeMap = new HashMap<>();
            for (String member : targetMembers) {
                memberTimeMap.put(member, new ArrayList<>());
            }

            for (SearchTrajectoryDetailVo detail : travelHallDetails) {
                String passengerInfo = detail.getPassInfo();
                LocalDateTime passTime = detail.getPassDate();

                if (targetMembers.contains(passengerInfo) && passTime != null) {
                    memberTimeMap.get(passengerInfo).add(passTime);
                }
            }

            // 排序时间列表
            memberTimeMap.values().forEach(list -> list.sort(LocalDateTime::compareTo));

            // 统计每对之间的同行次数（时间差 ≤30分钟）
            // 使用 Map<"A", Map<"B", Integer>> 存储 A 与 B 的同行次数
            Map<String, Map<String, Integer>> coFrequencyMap = new HashMap<>();

            List<String> members = new ArrayList<>(targetMembers);
            int size = members.size();

            for (int i = 0; i < size; i++) {
                for (int j = i + 1; j < size; j++) {
                    String a = members.get(i);
                    String b = members.get(j);

                    int count = countCoTravelWithin30Minutes(memberTimeMap.get(a), memberTimeMap.get(b));

                    // 双向存储
                    coFrequencyMap.computeIfAbsent(a, k -> new HashMap<>()).put(b, count);
                    coFrequencyMap.computeIfAbsent(b, k -> new HashMap<>()).put(a, count);
                }
            }

            // 3. 构建最终返回结果：List<PeerRelationshipVo>
            List<PeerRelationshipVo> result = new ArrayList<>();
            for (String name : targetMembers) {
                PeerRelationshipVo relationship = new PeerRelationshipVo();
                relationship.setPassName(name);

                List<PeerPersonVo> detailList = new ArrayList<>();
                int totalCount = 0;

                Map<String, Integer> peerMap = coFrequencyMap.get(name);
                if (peerMap != null) {
                    for (Map.Entry<String, Integer> entry : peerMap.entrySet()) {
                        String other = entry.getKey();
                        int freq = entry.getValue();
                        if (freq > 0) {
                            PeerPersonVo detail = new PeerPersonVo();
                            detail.setPassName(name);
                            detail.setPassNameOther(other);
                            detail.setFrequency(freq);
                            detailList.add(detail);
                            totalCount += freq;
                        }
                    }
                }

                relationship.setFrequency(totalCount);
                relationship.setDetailTimes(detailList);
                result.add(relationship);
            }

            log.info("同行关系分析完成，结果: {}", result);
            return result;
        } else {
            log.info("查询数据为空！");
            return new ArrayList<>();
        }
    }

    /**
     * 计算两个人通行时间相差 <= 30分钟的配对次数
     */
    private int countCoTravelWithin30Minutes(List<LocalDateTime> timesA, List<LocalDateTime> timesB) {
        int count = 0;
        int i = 0, j = 0;

        while (i < timesA.size() && j < timesB.size()) {
            LocalDateTime t1 = timesA.get(i);
            LocalDateTime t2 = timesB.get(j);
            long minutesDiff = Math.abs(ChronoUnit.MINUTES.between(t1, t2));

            if (minutesDiff <= 30) {
                count++;
                i++;
                j++;
            } else if (t1.isBefore(t2)) {
                i++;
            } else {
                j++;
            }
        }

        return count;
    }
}
