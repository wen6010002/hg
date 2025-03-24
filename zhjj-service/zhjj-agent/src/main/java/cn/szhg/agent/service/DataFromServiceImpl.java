package cn.szhg.agent.service;


import cn.gov.customs.casp.sdk.h4a.OguBeanReaderHelper;
import cn.gov.customs.casp.sdk.h4a.entity.OrganizationChildren;
import cn.gov.customs.casp.sdk.h4a.entity.UsersInGroups;
import cn.gov.customs.casp.sdk.h4a.enumdefines.ListObjectCategories;
import cn.gov.customs.casp.sdk.h4a.enumdefines.ObjectStatusCategories;
import cn.gov.customs.casp.sdk.h4a.enumdefines.ViewCategory;
import cn.gov.customs.casp.sdk.h4a.ogu.ws.GroupCategory;
import cn.gov.customs.casp.sdk.h4a.ogu.ws.IOguReaderGetOrganizationChildrenCupaaFaultArgsFaultFaultMessage;
import cn.gov.customs.casp.sdk.h4a.ogu.ws.IOguReaderGetUsersInGroupsCupaaFaultArgsFaultFaultMessage;
import cn.gov.customs.casp.sdk.h4a.ogu.ws.OrganizationCategory;
import cn.szhg.agent.config.AppProperty;
import cn.szhg.api.sync.request.UsersInfoGroupsRequestParam;
import cn.szhg.api.sync.service.DataFromService;
import com.alibaba.fastjson2.JSON;
import org.apache.commons.io.FileUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.Executors;

/**
 * Description
 *
 * @author 30597
 * @since 2025-01-10 15:27
 */
@Service
public class DataFromServiceImpl implements DataFromService {
    @Autowired
    private AppProperty appProperty;

    @Override
    public OrganizationChildren[] getBeanOrganizationChildren(){
        if (appProperty.getApiTest().isEnabled()) {
            try {
                //从本地文件中读取数据
                String filePath = "D:\\Working\\HG\\synchronous-agent\\original-data.json";
                String json = FileUtils.readFileToString(new File(filePath), "UTF-8");
                return JSON.parseArray(json, OrganizationChildren.class).toArray(new OrganizationChildren[0]);
            } catch (IOException e) {
                return new OrganizationChildren[0];
            }
        }
        OguBeanReaderHelper helper = new OguBeanReaderHelper();
        String extraAttributes = "STATUS,GLOBAL_SORT,RANK_NAME,SIDELINE,FIRST_NAME,LAST_NAME,NOTE,ATTRIBUTES,RANK_CODE,INNER_SORT,CREATE_TIME,MODIFY_TIME,PERSON_ID,SYSCONTENT1,SYSCONTENT2,SYSCONTENT3,SYSDISTINCT1,SYSDISTINCT2,OUSYSCONTENT1,OUSYSCONTENT2,OUSYSCONTENT3,OUSYSDISTINCT1,OUSYSDISTINCT2,E_MAIL";
        try {

        return helper.getBeanOrganizationChildren(
                "CCIC_VIEW",
                ViewCategory.ViewCode, "中国海关\\深圳海关",
                OrganizationCategory.ORG_ALL_PATH_NAME,
                ListObjectCategories.All, ObjectStatusCategories.Common, 0,
                "", "", "", 0, extraAttributes
        );
        } catch (IOguReaderGetOrganizationChildrenCupaaFaultArgsFaultFaultMessage e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public UsersInGroups[] getBeanUsersInfoGroups(UsersInfoGroupsRequestParam request)  {
        if (appProperty.getApiTest().isEnabled()) {
            UsersInGroups[] list = new UsersInGroups[2];
            list[0] = new UsersInGroups();
            list[1] = new UsersInGroups();
            return list;
        }
        String extraAttributes = "STATUS,GLOBAL_SORT,RANK_NAME,SIDELINE,FIRST_NAME,LAST_NAME,NOTE,ATTRIBUTES,RANK_CODE,INNER_SORT,CREATE_TIME,MODIFY_TIME,PERSON_ID,SYSCONTENT1,SYSCONTENT2,SYSCONTENT3,SYSDISTINCT1,SYSDISTINCT2,OUSYSCONTENT1,OUSYSCONTENT2,OUSYSCONTENT3,OUSYSDISTINCT1,OUSYSDISTINCT2,E_MAIL";
        OguBeanReaderHelper helper = new OguBeanReaderHelper();
        try {
            return helper.getBeanUsersInGroups(
                    "CCIC_VIEW",
                    ViewCategory.ViewCode, request.getGroupValues(),
                    GroupCategory.GROUP_ALL_PATH_NAME, "",
                    ObjectStatusCategories.Common, extraAttributes
            );
        }catch (IOguReaderGetUsersInGroupsCupaaFaultArgsFaultFaultMessage e){
            throw new RuntimeException(e);
        }
    }

    public String getBeanOrganizationChildrenString() {
        return "hello";
    }

}
