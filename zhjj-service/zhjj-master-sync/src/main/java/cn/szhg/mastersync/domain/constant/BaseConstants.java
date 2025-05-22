package cn.szhg.mastersync.domain.constant;



import cn.szhg.mastersync.infrastructure.properties.ZkbhProperties;
import cn.szhg.mastersync.utils.SpringUtil;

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



}
