package cn.szhg.agent.controller;

import cn.gov.customs.casp.sdk.h4a.entity.OrganizationChildren;
import cn.szhg.agent.config.AppProperty;
import cn.szhg.api.sync.service.DataFromEncryptService;
import cn.szhg.api.sync.service.DataFromService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Description
 *
 * @author 30597
 * @since 2025-05-21 17:16
 */
@RestController
@RequestMapping("/test")
public class TestController {
    @Autowired
    private DataFromEncryptService dataFromEncryptService;
    @Autowired
    private DataFromService dataFromService;
    @Autowired
    private AppProperty appProperty;

    @RequestMapping("/all-user-service")
    public OrganizationChildren[] allUserService() {
        if (!appProperty.getApiSecurity().isEnabled()) {
            return dataFromService.getBeanOrganizationChildren();
        } else return null;
    }
}
