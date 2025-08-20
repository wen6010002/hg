  package cn.szhg.tduck.treasure.service.mange;


import cn.szhg.tduck.treasure.entity.dataAnalysis.TreasureFileEntity;
import cn.szhg.tduck.treasure.entity.manage.TreasureRelationEntity;
import cn.szhg.tduck.treasure.service.TreasureFileService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockMultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;

@SpringBootTest
public class TreasureRelationServiceTest {

    @Autowired
    private TreasureRelationService treasureRelationService;

    @Autowired
    private TreasureFileService treasureFileService;




    @Test
    public void testReadRelationByExcelBatch() throws IOException {
        // 处理单个文件
        String filePath = "C:\\Users\\16262\\Desktop\\关纪通\\国监查【2023】第014523号\\公安部同户人（定向查询）\\陈妍绚_440582199011072320_国监查【2023】第014523号__1.xlsx";

        File file = new File(filePath);
        FileInputStream input = new FileInputStream(file);

        String originalFilename = file.getName();
        String contentType = getContentType(originalFilename);
        MockMultipartFile multipartFile = new MockMultipartFile(
                "file",
                originalFilename,
                contentType,
                input
        );

        String caseId = "123";

        // 上传并处理文件
        List<TreasureFileEntity> fileList = treasureFileService.getUploadTreasureInfo(multipartFile, caseId);

        // 读取关系数据
        List<TreasureRelationEntity> treasureRelationEntities = treasureRelationService.readRelationByExcel(fileList);
        System.out.println(treasureRelationEntities);
    }

    private String getContentType(String fileName) {
        if (fileName.endsWith(".xlsx")) {
            return "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
        } else if (fileName.endsWith(".xls")) {
            return "application/vnd.ms-excel";
        } else {
            return "application/octet-stream";
        }
    }




}
