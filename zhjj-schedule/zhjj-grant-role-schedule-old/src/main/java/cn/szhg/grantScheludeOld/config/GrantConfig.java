package cn.szhg.grantScheludeOld.config;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Data
@RefreshScope
@Component
@ConfigurationProperties(prefix = "grant")
public class GrantConfig {

    /**
     * 监察室正主任用户列表（用户关号）
     */
    private List<String> jianchaZhengZhuRenList = List.of();

    /**
     * 监察科信息数据监督科副主任用户列表（用户关号）
     */
    private List<String> jianchaXinjianFuZhuRenList = List.of();

    /**
     * 监察科案件管理科角色副主任用户列表（用户关号）
     */
    private List<String> jianchaAnjianFuZhuRenList = List.of();

    /**
     * 党廉使用角色所属的三级部门名称
     */
    private List<String> dangLianRoleDepartmentNameList = List.of("人事政工科", "综合科", "室领导", "处领导", "关领导", "局领导", "信息数据监督科", "案件管理科", "分局领导");
    /**
     * 党廉使用角色所属的部门id
     */
    private List<String> dangLianRoleDepartmentIdList = List.of();

    /**
     * 巡查填报权限所属的三级部门名称
     */
    private List<String> xunChaTianBaoRoleDepartmentNameList = List.of("人事政工科");

    /**
     * 巡查审批权限所属的三级部门名称
     */
    private List<String> xunChaShenPiRoleDepartmentNameList = List.of("室领导", "处领导", "关领导", "局领导", "分局领导", "纪检监察一科", "派驻监督管理一科", "派驻监督管理二科", "派驻监督管理三科");
    /**
     * 巡查审批权限所属的二级部门名称和三级部门名称
     */
    private Map<String, List<String>> xunChaShenPiRoleDepartmentNameListMap =
            Map.of("机关党委（思想政治工作办公室、党委宣传部、党委巡察工作办公室）", List.of("综合科"),
                    "人事处（党委组织部）", List.of("综合科"),
                    "巡察办", List.of("巡察科"));

    /**
     * 大脑组派驻所属的三级部门名称
     */
    private List<String> analysisZuoPaiZhuDepartmentNameList = List.of("人事政工科", "综合科", "室领导", "处领导", "关领导", "局领导", "分局领导", "信息数据监督科", "案件管理科");

    /**
     * 画像组派驻所属的三级部门名称
     */
    private List<String> profileZuoPaiZhuDepartmentNameList = List.of("人事政工科", "综合科", "室领导", "处领导", "关领导", "局领导", "分局领导", "信息数据监督科", "案件管理科");

    /**
     * 深大管理员（用户关号）
     */
    private List<String> shenDaAdminUsernameList = List.of("5317901");
    /**
     * 后勤管理员（用户关号）
     */
    private List<String> houQinAdminUsernameList = List.of("5326631");
}