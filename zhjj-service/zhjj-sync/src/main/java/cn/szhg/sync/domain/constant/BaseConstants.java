package cn.szhg.sync.domain.constant;


import cn.szhg.sync.properties.ZkbhProperties;
import cn.szhg.sync.utils.SpringUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.support.PropertiesLoaderUtils;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.*;

public class BaseConstants {


    public static final String SHENZHEN_NAME = "深圳海关";

    /**
     * 21个职能单位信息
     * select * from sys_dept where name = '办公室（党委办公室）' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '法规处' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '综合业务处' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '自贸区和特殊区域发展处' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '关税处' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '卫生检疫处' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '动植物检疫处' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '进出口食品安全处' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '商品检验处' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '口岸监管处' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '行邮监管处' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '统计分析处' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '企业管理和稽查处' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '财务处' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '科技处' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '督察内审处' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '人事处（党委组织部）' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '教育处' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '机关党委（思想政治工作办公室、党委宣传部、党委巡察工作办公室）' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '监察室（党委纪检组）' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '离退休干部办公室' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     */
    public static final String ZHINENG_BANGONGSHI = "办公室（党委办公室）";
    public static final String ZHINENG_FAGUICHU = "法规处";
    public static final String ZHINENG_ZONGHEYEWUCHU = "综合业务处";
    public static final String ZHINENG_ZIMAOQUFAZHANCHU = "自贸区和特殊区域发展处";
    public static final String ZHINENG_GUANSHUICHU = "关税处";
    public static final String ZHINENG_WEISHENGJIANYICHU = "卫生检疫处";
    public static final String ZHINENG_DONGZHIWUJIANYICHU = "动植物检疫处";
    public static final String ZHINENG_JINCHUKOUSHIPINANQUANCHU = "进出口食品安全处";
    public static final String ZHINENG_SHANGPINJIANCHACHU = "商品检验处";
    public static final String ZHINENG_KOUANJIANGUANCHU = "口岸监管处";
    public static final String ZHINENG_XINGYOUJIANGUANCHU = "行邮监管处";
    public static final String ZHINENG_TONGJIFENXICHU = "统计分析处";
    public static final String ZHINENG_QIYEGUANLIANDJICHACHU = "企业管理和稽查处";
    public static final String ZHINENG_CAIWUCHU = "财务处";
    public static final String ZHINENG_KEJICHU = "科技处";
    public static final String ZHINENG_DUCHANEISHENCHU = "督察内审处";
    public static final String ZHINENG_RENSHICHU = "人事处（党委组织部）";
    public static final String ZHINENG_JIAOYUCHU = "教育处";
    public static final String ZHINENG_JIGUANDANGWEI = "机关党委（思想政治工作办公室、党委宣传部、党委巡察工作办公室）";
    public static final String ZHINENG_JIANCHASHI = "监察室（党委纪检组）";
    public static final String ZHINENG_JIANCHASHI_ANGUANKE = "案件监督管理科";
    public static final String ZHINENG_JIANCHASHI_JIANCHA_FIRST = "纪检监察一科";
    public static final String ZHINENG_JIANCHASHI_JIANCHA_FIRST_NEW = "信息数据监督科"; // 更名
    public static final String ZHINENG_JIANCHASHI_JIANCHA_TWO = "纪检监察二科";
    public static final String ZHINENG_JIANCHASHI_JIANCHA_THREE = "纪检监察三科";
    public static final String ZHINENG_JIANCHASHI_SHENLI = "审理科";
    public static final String ZHINENG_JIANCHASHI_ZONGHE = "综合科";
    //public static final String ZHINENG_JIANCHASHI_LIANLUO= "派驻纪检组联络科" ;
    public static final String ZHINENG_JIANCHASHI_LIANLUO_NEW = "纪检监察一科";  // 更名


    public static final String ZHINENG_JIANCHASHI_SHILINGDAO = "室领导";
    public static final String SHENZHEN_GUANLINGDAO = "关领导";
    public static final String ZHINENG_LITUIXIUGANBU = "离退休干部办公室";


    // 整个深圳海关下的隶属关
    /**
     * select * from sys_dept where name = '深圳宝安机场海关' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '深圳湾海关' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '罗湖海关' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '文锦渡海关' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '沙头角海关' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '蛇口海关' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '大鹏海关' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '莲塘海关（筹）' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '大铲湾海关' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '三门岛海关' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '西九龙站海关' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '深圳邮局海关' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '梅林海关' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '福强海关' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '沙湾海关' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '南头海关' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '福中海关' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '前海海关' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '同乐海关' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '布吉海关' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '笋岗海关' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '福田海关' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '梅沙海关' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '观澜海关' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '西沥海关' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '龙岗海关' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '坪山海关' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '惠州海关' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '惠州港海关' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '惠东海关' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '深圳海关风险防控分局' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     * select * from sys_dept where name = '皇岗海关' and parent_id = 'a9c326fca8c04e2197ee8b6c6d4d36b1' ;
     */
    public static final String LISHUGUAN_SHENZHENBAOANJICHANG = "深圳宝安机场海关";
    public static final String LISHUGUAN_SHENZHENWAN = "深圳湾海关";
    public static final String LISHUGUAN_LUOHU = "罗湖海关";
    public static final String LISHUGUAN_WENJINDU = "文锦渡海关";
    public static final String LISHUGUAN_SHATOUJIAO = "沙头角海关";
    public static final String LISHUGUAN_SHEKOU = "蛇口海关";
    public static final String LISHUGUAN_DAPENG = "大鹏海关";
    public static final String LISHUGUAN_LIANTANG_CHOU = "莲塘海关（筹）";
    public static final String LISHUGUAN_LIANTANG = "莲塘海关";
    public static final String LISHUGUAN_DACHANWAN = "大铲湾海关";
    public static final String LISHUGUAN_SANMENDAO = "三门岛海关";
    public static final String LISHUGUAN_XIJIULONG = "西九龙站海关";
    public static final String LISHUGUAN_SHENZHENYOUJU = "深圳邮局海关";
    public static final String LISHUGUAN_MEILIN = "梅林海关";
    public static final String LISHUGUAN_FUQIANG = "福强海关";
    public static final String LISHUGUAN_SHAWAN = "沙湾海关（运管）";
    public static final String LISHUGUAN_NANTOU = "南头海关";
    public static final String LISHUGUAN_FUZHONG = "福中海关";
    public static final String LISHUGUAN_QIANHAI = "前海海关";
    public static final String LISHUGUAN_TONGLE = "同乐海关";
    public static final String LISHUGUAN_BUJI = "布吉海关";
    public static final String LISHUGUAN_SUNGANG = "笋岗海关";
    public static final String LISHUGUAN_FUTIAN = "福田海关";
    public static final String LISHUGUAN_MEISHA = "梅沙海关";
    public static final String LISHUGUAN_GUANLAN = "观澜海关";
    public static final String LISHUGUAN_XILI = "西沥海关";
    public static final String LISHUGUAN_LONGGANG = "龙岗海关";
    public static final String LISHUGUAN_PINSHAN = "坪山海关";
    public static final String LISHUGUAN_HUIZHOU = "惠州海关";
    public static final String LISHUGUAN_HUIZHOUGANG = "惠州港海关";
    public static final String LISHUGUAN_HUIDONG = "惠东海关";
    public static final String LISHUGUAN_SHENZHENHAIGUANFENGXIANFANGKONG = "深圳海关风险防控分局";
    public static final String LISHUGUAN_HUANGGANG = "皇岗海关";

    public static final String HUANGGANG_RENSHI = "人事政工处";
    public static final String HUANGGANG_RENSHI_RENSHIKE = "人事科";
    public static final String HUANGGANG_RENSHI_DANGFENGDANGJIKE = "党风党纪科";

    public static final String SHENZHEN_CUSTOM_DANWEI_APPROVALDEPT = "各单位主要负责人";

    public static final List<String> SHI_APPROVAL_TO_GUAN_APPROVAL = new ArrayList<>();


    //public static final String WANG_JING_XI = "5379280";
    //public static final String LI_JIN_BIN = "5396180";

    public static final List<String> ZHINENG_LIST = new ArrayList<>();  // 所有的职能部门下的名称

    public static final List<String> LISHUGAUN_LIST = new ArrayList<>(); // 所有隶属关的名称

    public static final List<String> NO_LIMITED_SUBMIT_DFLZ = new ArrayList<>(); // 没有被限制住提交人范围的单位信息集合（限制被提交人的关区+真实性等等）

    public static final List<String> DFLZ_COMMON = new ArrayList<>(); // 单独给监察室授权

    static {
        //获取配置文件
        ZkbhProperties zkbhProperties = SpringUtil.getBean(ZkbhProperties.class);
        ZHINENG_LIST.add(ZHINENG_BANGONGSHI);
        ZHINENG_LIST.add(ZHINENG_FAGUICHU);
        ZHINENG_LIST.add(ZHINENG_ZONGHEYEWUCHU);
        ZHINENG_LIST.add(ZHINENG_ZIMAOQUFAZHANCHU);
        ZHINENG_LIST.add(ZHINENG_GUANSHUICHU);
        ZHINENG_LIST.add(ZHINENG_WEISHENGJIANYICHU);
        ZHINENG_LIST.add(ZHINENG_DONGZHIWUJIANYICHU);
        ZHINENG_LIST.add(ZHINENG_JINCHUKOUSHIPINANQUANCHU);
        ZHINENG_LIST.add(ZHINENG_SHANGPINJIANCHACHU);
        ZHINENG_LIST.add(ZHINENG_KOUANJIANGUANCHU);
        ZHINENG_LIST.add(ZHINENG_XINGYOUJIANGUANCHU);
        ZHINENG_LIST.add(ZHINENG_TONGJIFENXICHU);
        ZHINENG_LIST.add(ZHINENG_QIYEGUANLIANDJICHACHU);
        ZHINENG_LIST.add(ZHINENG_CAIWUCHU);
        ZHINENG_LIST.add(ZHINENG_KEJICHU);
        ZHINENG_LIST.add(ZHINENG_DUCHANEISHENCHU);
        ZHINENG_LIST.add(ZHINENG_RENSHICHU);
        ZHINENG_LIST.add(ZHINENG_JIAOYUCHU);
        ZHINENG_LIST.add(ZHINENG_JIGUANDANGWEI);
        ZHINENG_LIST.add(ZHINENG_JIANCHASHI);
        ZHINENG_LIST.add(ZHINENG_LITUIXIUGANBU);

        DFLZ_COMMON.add(ZHINENG_JIANCHASHI);

        LISHUGAUN_LIST.add(LISHUGUAN_SHENZHENBAOANJICHANG);
        LISHUGAUN_LIST.add(LISHUGUAN_SHENZHENWAN);
        LISHUGAUN_LIST.add(LISHUGUAN_LUOHU);
        LISHUGAUN_LIST.add(LISHUGUAN_WENJINDU);
        LISHUGAUN_LIST.add(LISHUGUAN_SHATOUJIAO);
        LISHUGAUN_LIST.add(LISHUGUAN_SHEKOU);
        LISHUGAUN_LIST.add(LISHUGUAN_DAPENG);
        LISHUGAUN_LIST.add(LISHUGUAN_LIANTANG);
        LISHUGAUN_LIST.add(LISHUGUAN_LIANTANG_CHOU);
        LISHUGAUN_LIST.add(LISHUGUAN_DACHANWAN);
        LISHUGAUN_LIST.add(LISHUGUAN_SANMENDAO);
        LISHUGAUN_LIST.add(LISHUGUAN_XIJIULONG);
        LISHUGAUN_LIST.add(LISHUGUAN_SHENZHENYOUJU);
        LISHUGAUN_LIST.add(LISHUGUAN_MEILIN);
        LISHUGAUN_LIST.add(LISHUGUAN_FUQIANG);
        LISHUGAUN_LIST.add(LISHUGUAN_SHAWAN);
        LISHUGAUN_LIST.add(LISHUGUAN_NANTOU);
        LISHUGAUN_LIST.add(LISHUGUAN_FUZHONG);
        LISHUGAUN_LIST.add(LISHUGUAN_QIANHAI);
        LISHUGAUN_LIST.add(LISHUGUAN_TONGLE);
        LISHUGAUN_LIST.add(LISHUGUAN_BUJI);
        LISHUGAUN_LIST.add(LISHUGUAN_SUNGANG);
        LISHUGAUN_LIST.add(LISHUGUAN_FUTIAN);
        LISHUGAUN_LIST.add(LISHUGUAN_MEISHA);
        LISHUGAUN_LIST.add(LISHUGUAN_GUANLAN);
        LISHUGAUN_LIST.add(LISHUGUAN_XILI);
        LISHUGAUN_LIST.add(LISHUGUAN_LONGGANG);
        LISHUGAUN_LIST.add(LISHUGUAN_PINSHAN);
        LISHUGAUN_LIST.add(LISHUGUAN_HUIZHOU);
        LISHUGAUN_LIST.add(LISHUGUAN_HUIZHOUGANG);
        LISHUGAUN_LIST.add(LISHUGUAN_HUIDONG);
        LISHUGAUN_LIST.add(LISHUGUAN_SHENZHENHAIGUANFENGXIANFANGKONG);
        LISHUGAUN_LIST.add(LISHUGUAN_HUANGGANG);
        SHI_APPROVAL_TO_GUAN_APPROVAL.add(zkbhProperties.getAprovalUsername());
        //SHI_APPROVAL_TO_GUAN_APPROVAL.add(WANG_JING_XI);
        //SHI_APPROVAL_TO_GUAN_APPROVAL.add(LI_JIN_BIN);

        NO_LIMITED_SUBMIT_DFLZ.add(ZHINENG_RENSHICHU);
    }


    /**
     * 系统菜单名称
     */
    public static final String MENU_DFLZ = "党廉意见申请";
    public static final String MENU_XSCZ = "线索处置";
    public static final String MENU_XSCZ_PENDING = "线索办理";
    public static final String MENU_XSCZ_DONE = "线索查询";
    public static final String MENU_XFGL = "信访管理";
    public static final String MENU_THHX = "谈话函询";
    public static final String MENU_THHX_PENDING = "谈话函询办理";
    public static final String MENU_THHX_DONE = "谈话函询查询";
    public static final String MENU_RCXX = "日常信息";
    public static final String MENU__KESHI_RCXX = "人员维护";       //日常下的科室维护   0701修改为人员维护
    public static final String MENU_CBHS = "初步核实";
    public static final String MENU_LASC = "立案审查";
    public static final String MENU_LATJ = "类案推荐";

    public static final String MENU_AJSL = "案件审理";
    public static final String MENU_FUZHU = "辅助功能";
    public static final String MENU_ZBBS = "指标报送";
    public static final String MENU_PZJD = "派驻监督";
    public static final String MENU_XTJK = "系统监控";
    public static final String MENU_XTRZ = "系统日志";
    public static final String MENU_ZXYH = "在线用户";

    public static final String MENU_PZKH = "派驻考核";
    public static final String MENU_ZJWZ = "执纪问责";
    public static final String MENU_HFDJ = "回访登记";
    public static final String MENU_JDZJ = "处分决定执行";      //0630将监督执纪修改为处分决定执行
    public static final String MENU_CBHS_PENDING = "初步核实办理";
    public static final String MENU_CBHS_DONE = "初步核实查询";
    public static final String MENU_YACG = "以案促改";
    public static final String MENU_ZDSXBG = "重大事项报告";

    public static final String PZKH_ALL_FINALASSESS_INFO = "纪检监察二科,纪检监察三科,派驻纪检组联络科,案件监督管理科,综合科,纪检监察一科,审理科";
    public static final String MENU_ZZJD = "政治监督";
    public static final String MENU_SZXT = "四种形态";


    public static final Map<String, List<String>> CONSTANT_MAP;

    static {
        // 创建一个可变的 Map 并填充数据
        Map<String, List<String>> tempMap = new HashMap<>();
        tempMap.put("7f5922558b6a4b6e810ee43ce8db960a", Arrays.asList(

                // 党委第一派驻纪检组（驻皇岗海关）
                "7b77a71f46289809445016ea56318007",
                // 第一派驻纪检组
                "8efffda32d49a4014c52797be869651e",
                // 党委第四派驻纪检组（驻罗湖海关）
                "c162d6b2cf29b24744be6a7627af4eda",
                // 第四派驻纪检组
                "89f0180cddd24c77858983206ac44e8c",
                // 党委第五派驻纪检组（驻文锦渡海关）
                "61e947784701afa543b632fbe81c2741",
                // 第五派驻纪检组
                "91a3aaeb16cf80d940b4ee0b8a14c433",
                // 党委第九派驻纪检组（驻莲塘海关）
                "0e68cab9eda884144d2374db15f58194",
                // 第九派驻纪检组
                "5bdb0a925862b8744060496c813ee4d5",
                // 第九派驻纪检组
                "ac0c162dd1b683a4421ab4c3740894ee",
                // 党委第十二派驻纪检组（驻西九龙站海关）
                "91ef0d411d11ab6441cda19ced1ab2c8",
                // 第十二派驻纪检组
                "dfc63fed9b5ca0244805525f4270527f",
                // 党委第十五派驻纪检组（驻福强海关）
                "ab17d39f95ba9b4f4eac4bbfe77d9039",
                // 第十五派驻纪检组
                "8b7118a174c7a2ea4a351205fe8627eb",
                // 党委第十六派驻纪检组（驻沙湾海关）
                "0bd3de03f5e8a5c24440507cf6947bb6",
                // 第16派驻纪检组
                "cf413abd78339ad74435caaccb0b85d3",
                // 党委第十八派驻纪检组
                "b799c4a5f7d9aabb4c36925486d2fbe2",
                // 党委第十八派驻纪检组（驻福中海关、风险分局）
                "426a50b26d5481fa45d0d24258d163d1",
                // 第十八派驻纪检组
                "5d14994b63dcb4f44ec0a8ed68b6d54f",
                // 党委第二十二派驻纪检组（驻笋岗海关）
                "1294e0bf5943aa39454c15107ebf4b77",
                // 第二十二派驻纪检组
                "8a90355942d4be8945746483a9707073",
                // 党委第二十三派驻纪检组（驻福田海关）
                "fad23b07b82a8ab6481f65e4a5c00a79",
                // 第二十三派驻纪检组
                "ac74f5f8fa46bf594b20e9cb57164010"

        ));
        tempMap.put("6747b1285b47481285c99634b9830bb5", Arrays.asList(
                "7b8440da93fbba284550400b7b9a10dc", "61657670c8fd80b84e837a3a70e57863",
                "74898f676142ad4b4ffded71dc69f100", "280dfa76d257a89f4248fa3c52b9c352",
                "8cabf394b64baf434272bded51822e33", "ee06afd33ecf4449964bd83d1d2c51ec",
                "a6547fb844488eaf4d7a7d33a8f88c88", "95551edbb83f8aac41bbc4bc6dc91eb2",
                "84b26e86797fb0ff4c004f37f0396651", "46052124ee7bb9fb41ce6b6a784e1cea",
                "9f0528ad67bba03c4a25eeafa7f6ea87", "9bcd292ec86e4ba0badfc769b93532da",
                "e1d3fe97f661b0744cd023d1f129180b", "e49e48d36e399d5b41419417431a20f5",
                "0ca64b4bd9959fe44430ca7d8cc9e3f6", "ea9f2683cb95899849b24789d7b60106",
                "fd7f71a1bb5785664af6732ace36a0c5", "846d348a7d1ba67542a5ce52a5e9050a",
                "c2e0fee28d5fa05540523df9954d004b", "46a2dd1b60dfaef741ce11c5520c9ea0",
                "dc586571c795b8cf41a28f6972644579", "d080c135be3b83a9473bbede62fbb590"));
        tempMap.put("fd6eee2e8c8f4bea8da03fb8eab12b7a", Arrays.asList(
                "37736d7e3bd2b9a34372be094ee25d4c", "e7246acb0349b63b4bc05fceaaa529f0",
                "dc29126d2d9fb7b64d8da21134563c9d", "dc0e0c8edd66b6a649e66461027b2cec",
                "c694eea6c413874848f0fef352e9a37d",
                "4d5466b8a4b7b72b457eafa366028bcc", "c96d3eb732a441aabc82a52ea446df7e",
                "301c366ede4bab344893291496e6ad71", "43f4a92659639ef04846296afa2bbbca",
                "bb148b3e6597945047865c021490a03b", "5cbb6387b19d87924b9f555167daf060",
                "a464ee4ffd238788462e013178c5a26b", "a8834e7c3ae0afdc4336f6ed83a1fa19",
                "ed19d50f2992b8a5466cc8da943ffb28", "fc40dc23e7c4a5ca4dc741c9da723ef9",
                "74e38e60c3f1928e48371e711ef0d89c", "66de17d414104343880efa71851f0b1f",
                "3bd4ba41d9dea3b741fb23cf4dd6c8ae", "e8c1e048f99d4fa18de9d4ca62c1f093"
        ));
        // 将可变的 Map 包装为不可变的 Map
        CONSTANT_MAP = Collections.unmodifiableMap(tempMap);
    }

}
