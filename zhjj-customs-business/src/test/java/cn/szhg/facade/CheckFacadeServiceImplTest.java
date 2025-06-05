package cn.szhg.facade;

import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * 集成测试 CheckFacadeServiceImpl
 */
@SpringBootTest
public class CheckFacadeServiceImplTest {

    @Autowired
    private CheckFacadeService checkFacadeService;

    /**
     * 测试 selectPersonName 方法
     */
    @Test
    void testSelectPersonName() {
        Integer result = checkFacadeService.selectPersonName();
        assertNotNull(result, "查询结果不应为空");
        System.out.println("selectPersonName 结果: " + result);
    }

    /**
     * 测试 getDetail 方法（验证是否正常执行）
     */
    @Test
    void testGetDetail() {
        // 构造请求参数
        CheckDetailRequestDto dto = new CheckDetailRequestDto();
        dto.setRecordNo("531420250000012139");

        // 分页参数
        int pageNum = 1;
        int pageSize = 1;

        // 调用接口查询
        IPage<CheckDetailResponseVo> page = checkFacadeService.selectHitNotCheckDetail(dto, pageNum, pageSize);

        // 断言和输出结果
        assertNotNull(page, "分页结果不应为空");
        System.out.println("当前页数据数量：" + page.getRecords().size());
        System.out.println("总记录数：" + page.getTotal());

        for (CheckDetailResponseVo vo : page.getRecords()) {
            System.out.println(vo);
        }
    }

}
