package cn.szhg.smartbrain.modeling.service.impl;

import cn.szhg.smartbrain.modeling.dto.exportClues.ExportCluesDto;
import cn.szhg.smartbrain.modeling.entity.ModelInfo;
import cn.szhg.smartbrain.modeling.entity.constants.FieldConstants;
import cn.szhg.smartbrain.modeling.entity.utils.GoodsCategoryMapperUtils;
import cn.szhg.smartbrain.modeling.infrastructure.mysql.mapper.ExportCluesMapper;
import cn.szhg.smartbrain.modeling.service.ExportCluesService;
import cn.szhg.smartbrain.modeling.service.ModelInfoService;
import cn.szhg.smartbrain.modeling.vo.exportClues.ExportCluesVo;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Slf4j
@RequiredArgsConstructor
public class ExportCluesServiceImpl implements ExportCluesService {

    private final ExportCluesMapper exportCluesMapper;
    private final ModelInfoService modelInfoService;
    @Override
    public Page<ExportCluesVo> queryClues(Page<ExportCluesVo> page, ExportCluesDto exportCluesDto) {

        // 获取所有已处理的数据
        List<ExportCluesVo> processedClueList = exportCluesMapper.selectProcessedClues(exportCluesDto);
        processedClueList.forEach(vo -> vo.setModelCode(GoodsCategoryMapperUtils.getModelNameMappingValue(vo.getModelCode())));

        /*获取所有未处理数据
         * 1.首先获取指定业务领域（默认全部）
         * 2.再获取业务领域下所有模型的完全未处理的数据
         * */
        if (exportCluesDto.getDuration() == null) {
            List<ModelInfo> modelInfos = modelInfoService.queryAppointModelInfo(exportCluesDto);

            for (ModelInfo modelInfo : modelInfos) {
                List<ExportCluesVo> untreatedClueList = exportCluesMapper.selectUntreatedClues(modelInfo, exportCluesDto);
                untreatedClueList.forEach(vo -> vo.setResidentTeam(FieldConstants.getOperateMapping(vo.getCustomsCode())));
                processedClueList.addAll(untreatedClueList);
            }
        }
        // 分页处理（手动分页）
        int total = processedClueList.size();
        int fromIndex = (int) ((page.getCurrent() - 1) * page.getSize());
        int toIndex = Math.min((int) (page.getCurrent() * page.getSize()), total);

        List<ExportCluesVo> pagedList = fromIndex > total ? List.of() : processedClueList.subList(fromIndex, toIndex);

        // 构造分页对象返回
        return new Page<ExportCluesVo>()
                .setRecords(pagedList)
                .setCurrent(page.getCurrent())
                .setSize(page.getSize())
                .setTotal(total);
    }

    @Override
    public List<ExportCluesVo> queryExportClues(ExportCluesDto exportCluesDto) {
        // 获取所有已处理的数据
        List<ExportCluesVo> processedClueList = exportCluesMapper.selectProcessedClues(exportCluesDto);
        processedClueList.forEach(vo -> vo.setModelCode(GoodsCategoryMapperUtils.getModelNameMappingValue(vo.getModelCode())));

        /*获取所有未处理数据
         * 1.首先获取指定业务领域（默认全部）
         * 2.再获取业务领域下所有模型的完全未处理的数据
         * */
        if (exportCluesDto.getDuration() == null) {
            List<ModelInfo> modelInfos = modelInfoService.queryAppointModelInfo(exportCluesDto);

            for (ModelInfo modelInfo : modelInfos) {
                List<ExportCluesVo> untreatedClueList = exportCluesMapper.selectUntreatedClues(modelInfo, exportCluesDto);
                untreatedClueList.forEach(vo -> vo.setResidentTeam(FieldConstants.getOperateMapping(vo.getCustomsCode())));
                processedClueList.addAll(untreatedClueList);
            }
        }

        return processedClueList;
    }
}
