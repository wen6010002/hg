package cn.szhg.facade;

import cn.szhg.api.entity.CheckDetailGoodsVo;
import cn.szhg.api.customsbusiness.service.CheckFacadeService;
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
        // 这个方法没有返回值，但可以观察日志或断言数据库状态

    }
}
