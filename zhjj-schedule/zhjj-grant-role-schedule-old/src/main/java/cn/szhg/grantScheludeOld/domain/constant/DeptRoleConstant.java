package cn.szhg.grantScheludeOld.domain.constant;

import java.util.*;
import java.util.stream.Stream;

/**
 * 部门和角色对应关系常量
 */
public class DeptRoleConstant {

    /**
     * 深圳海关部门id
     */
    public static final String SHENZHEN_HAIGUAN_DEPT_ID = "a9c326fca8c04e2197ee8b6c6d4d36b1";

    // 部门名称常量
    /**
     * 监察室/信息数据监督科
     */
    public static final String DEPT_JCS_XINXI = "9cbd534cef0240a5a99518492a12fdea";
    /**
     * 监察室(党委机关)/综合科
     */
    public static final List<String> DEPT_JCS_DANGWEI_ZHONGHEKE =List.of( "97647cfa4e034af0b9424accb39fc7e0") ;
    /**
     * 监察室/案件管理科
     */
    public static final String DEPT_JCS_ANJIAN = "1d259856dd3d44889c52f886d2e37fe1";

    /**
     * 监察室/派驻监督科
     */
    public static final List<String> DEPT_JCS_PAIZHU_JINDU = List.of(
            "7f5922558b6a4b6e810ee43ce8db960a", // 派驻监督管理一科
            "6747b1285b47481285c99634b9830bb5",  // 派驻监督管理二科
            "fd6eee2e8c8f4bea8da03fb8eab12b7a",  // 派驻监督管理三科
            "81d17e5131584097ab368aa85ac6c3fd" // 纪检监察一科
    );

    /**
     * 监察室/办案科
     */
    public static final List<String> DEPT_JCS_BAAN = List.of(
            "b98015ed627e474cac493c1dd481b0c8", // 纪检监察二科
            "1297ea9db70749b5b264a5226ff83c9e"  // 纪检监察三科
    );
    /**
     * 监察室室领导
     */
    public static final String DEPT_JCS_LEADER = "e066f22a68e046b988ace1dce489bf32";


 // 角色名称常量
    /**
     * 信息数据监督科角色
     */
    public static final List<String> ROLE_XINXI = List.of("1801546254049337345", "1863409188018556929");
    /**
     * 案件管理科角色
     */
    public static final String ROLE_ANJIAN = "e896b7acf02d4a78b0602554cf39d79a";

    /**
     * 纪检监察一科;派驻监督管理一、二、三科角色
     */
    public static final String ROLE_JIANDU_JIANCHA = "f0b1fc79e74042e68361e996379946a7";

    /**
     * 派驻监督和监察
     */
    public static final List<String> ROLE_PAIZHU_JIANDU_JIANCHA = List.of("f0b1fc79e74042e68361e996379946a7", "1765928739093069825");

    /**
     * 派驻组角色授权
     */
    public static final List<String> ROLE_PAIZHUZHU = List.of("1765928851085180929", "1ea4cb56dcbf4c0095bf995ef61b6601");
    /**
     * 大脑派驻组角色授权
     */
    public static final List<String> ROLE_DAONAO_PAIZHUZHU = List.of("1810250130365542401");
    /**
     * 大脑信息数据监督科
     */
    public static final List<String> ROLE_DAONAO_XINXI = List.of("7198565550266519553");
    /**
     * 大脑全部权限
     */
    public static final List<String> ROLE_DAONAO_ADMIN = List.of("7198565550266519556");
    /**
     * 办案科角色
     */
    public static final String ROLE_BANAN = "06bdafd9ccd94b108f8a037f8f784320";
    /**
     * 巡查填报权限
     */
    public static final String ROLE_XUNCHATB = "1924303766462009345";
    /**
     * 巡查审批权限
     */
    public static final String ROLE_XUNCHASP = "1924305254299078657";
    /**
     * 党廉使用角色
     */
    public static final String ROLE_DANGLIAN = "7e35a3da305a4953b161f96769d171f0";
    /**
     * 画像权限
     */
    public static final String ROLE_HUAXIANG = "fd21dac73e9c4f7292a333d262ae00cc";

    /**
     * 综合科权限
     */
    public static final String ROLE_ZHONGHEKE = "7c4a9c304e3a4e048e307049a626000d";
    /**
     * 管理员权限
     */
    public static final List<String> ROLE_ADMIN = List.of("1767119964227743745", "e200bd0293e34d26a1b89ffc0c41a9ff");

    /**
     * 后勤管理中心
     */
    public static final List<String> ROLE_HOUQIN = List.of("1821388725004505090");

    public static final List<String> ROLE_ALL;

    static {
        List<String> roleList = new ArrayList<>();
        roleList.addAll(ROLE_XINXI);
        roleList.add(ROLE_ANJIAN);
        roleList.addAll(ROLE_PAIZHU_JIANDU_JIANCHA);
        roleList.addAll(ROLE_PAIZHUZHU);
        roleList.add(ROLE_BANAN);
        roleList.add(ROLE_XUNCHATB);
        roleList.add(ROLE_XUNCHASP);
        roleList.add(ROLE_DANGLIAN);
        roleList.add(ROLE_HUAXIANG);
        roleList.addAll(ROLE_ADMIN);
        roleList.addAll(ROLE_HOUQIN);

        ROLE_ALL=Collections.unmodifiableList(roleList);
    }
}