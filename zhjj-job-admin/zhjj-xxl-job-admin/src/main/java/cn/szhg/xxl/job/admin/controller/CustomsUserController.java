package cn.szhg.xxl.job.admin.controller;

import cn.szhg.xxl.job.admin.VO.CustomsNameVO;
import cn.szhg.xxl.job.admin.controller.annotation.PermissionLimit;
import cn.szhg.xxl.job.admin.infrastructure.mysql.mapper.CustomsDao;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

/**
 * @author xuxueli 2019-05-04 16:39:50
 */
@Controller
@RequestMapping("/customs")
public class CustomsUserController {

    @Resource
    private CustomsDao customsDao;


    @RequestMapping("/list")
    @ResponseBody
    @PermissionLimit(adminuser = true)
    public List<CustomsNameVO> findCustomsName(@RequestParam("username") String username) {
        return customsDao.findFilter(username,username);
    }
}
