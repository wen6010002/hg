package cn.szhg.tduck.adapter.bankStream;

import cn.szhg.tduck.adapter.ExcelTemplateAdapter;
import cn.szhg.tduck.storage.cloud.OssStorageFactory;
import cn.szhg.tduck.treasure.dto.ExcelHeadDto;
import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
import cn.szhg.tduck.treasure.entity.manage.TreasureRuleTransformEntity;
import cn.szhg.tduck.treasure.service.TreasureRuleTransformService;
import cn.szhg.tduck.treasure.util.TransactionExcelUtils;
import jakarta.annotation.Resource;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@Component
public abstract class BankStreamTemplateAdapter implements ExcelTemplateAdapter {

    @Resource
    private TreasureRuleTransformService treasureRuleTransformService;

    public List<TreasureRuleTransformEntity> queryRules(String  name) throws IOException {
        // 获取匹配的规则列表
        return treasureRuleTransformService.list().stream()
                .filter(item -> item.getName().contains(name))
                .toList();
    }

    public Sheet extracted(TreasureFileEntity treasureFile) throws IOException {
        // 1. 读取Excel文件
        InputStream inputStream = OssStorageFactory.getStorageService().downloadInputStream(treasureFile.getFilePath());
        Workbook workbook = TransactionExcelUtils.getWorkbook(inputStream, treasureFile.getFileName());
        Sheet sheet = workbook.getSheetAt(treasureFile.getSheetNum());
        return sheet;
    }
}
