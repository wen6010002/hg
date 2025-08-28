package cn.szhg.tduck.personnel.constant;

import cn.szhg.tduck.personnel.entity.PersonnelRuleEntity;

import java.util.*;

public interface PersonnelInformationConstants {
    Map<String,String> RULE_OF_PERSONNEL_INFORMATION = Collections.unmodifiableMap(new HashMap<String, String>() {{
        put("name", "姓名");
        put("sex", "性别");
        put("birthDate", "出生日期");
        put("idCard", "身份证号");
        put("nation", "民族");
        put("nativePlace", "籍贯");
        put("householdRegistration", "户籍地");
        put("formerName", "曾用名");
        put("age", "年龄");
        put("height", "身高");
        put("job", "职业");
        put("education", "文化程度");
        put("personelStatus", "人员状态");
        put("country", "籍贯国家");
        put("employUnit", "从业单位");
        put("relationshipWithHouseholrHead","与户主关系");
        put("householdLocation","户籍地区划");
        put("birthCounty","出身地国家/地区");
        put("birthLocation","出生地区划");
        put("maritalStatus","婚姻状况");
        put("militaryStatus","兵役情况");
        put("deathDate","死亡日期");
        put("image","照片");
    }});

    Map<String,String> RULE_OF_ACCOMMODATION = new HashMap<String,String>(){{
        put("name","姓名");
        put("sex","性别");
        put("nation","民族");
        put("birthDate","出生日期");
        put("type","证件类型");
        put("idCard","证件号码");
        put("hotelCode","旅店代码");
        put("province","省级名称");
        put("room","房间号码");
        put("checkInTime","入住时间");
        put("checkOutTime","离店时间");
        put("hotelContact","旅店联系号码");
        put("hotelName","旅店名称");
        put("hotelZoning","旅店区划");
        put("householdDetail","户籍地详情");
        put("householdZoning","户籍地区划");
        put("hotelAddress","旅店地址");
        put("image","照片");
    }};

    Map<String,String> RULE_OF_MAIN=new HashMap<String,String>(){{
        put("name","名称");
        put("tradingCounterpartyName","交易对方名称");
        put("relation","关系名称");
        put(" remarks","备注");
    }};

    PersonnelRuleEntity RULE_RELATION_MATCH_INFO=new PersonnelRuleEntity(1,"人员关系匹配信息表", RULE_OF_MAIN);
    PersonnelRuleEntity RULE_PERSONNEL_INFO=new PersonnelRuleEntity(2,"人员基本信息表", RULE_OF_PERSONNEL_INFORMATION);
    PersonnelRuleEntity RULE_ACCOMMODATION_INFO=new PersonnelRuleEntity(3,"人员住宿信息表", RULE_OF_ACCOMMODATION);
    static List<PersonnelRuleEntity> RULE_LIST=new ArrayList<PersonnelRuleEntity>(){{
        add(RULE_RELATION_MATCH_INFO);
        add(RULE_PERSONNEL_INFO);
        add(RULE_ACCOMMODATION_INFO);
    }};
}
