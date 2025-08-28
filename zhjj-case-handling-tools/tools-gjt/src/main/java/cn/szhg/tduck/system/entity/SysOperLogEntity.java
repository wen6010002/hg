//package cn.szhg.tduck.system.entity;
//
//import com.baomidou.mybatisplus.annotation.*;
//import com.fasterxml.jackson.annotation.JsonFormat;
//import lombok.Data;
//import lombok.EqualsAndHashCode;
//
//import java.time.LocalDateTime;
//
///**
// * 操作日志记录表 oper_log
// *
// * @author smalljop
// */
//@Data
//@TableName("sys_oper_log")
//@EqualsAndHashCode(callSuper = false)
//public class SysOperLogEntity {
//
//    private static final long serialVersionUID = 1L;
//
//    /**
//     * 主键  字符串,推荐为雪花算法
//     */
//    @TableId(type = IdType.ASSIGN_ID)
//    private String id;
//
//    /**
//     * 操作模块
//     */
//    private String title;
//
//    /**
//     * 业务类型（0其它 1新增 2修改 3删除）
//     */
//    private Integer businessType;
//
//    /**
//     * 业务类型数组
//     */
//    @TableField(exist = false)
//    private Integer[] businessTypes;
//
//    /**
//     * 请求方法
//     */
//    private String method;
//
//    /**
//     * 请求方式
//     */
//    private String requestMethod;
//
//    /**
//     * 操作类别（0:其它; 1:后台用户 ;2:手机端用户）
//     */
//    private Integer operatorType;
//
//    /**
//     * 操作人员
//     */
//    private String operName;
//
//    /**
//     * 部门名称
//     */
//    private String deptName;
//
//    /**
//     * 请求url
//     */
//    private String operUrl;
//
//    /**
//     * 操作地址
//     */
//    private String operIp;
//
//    /**
//     * 操作地点
//     */
//    private String operLocation;
//
//    /**
//     * 请求参数
//     */
//    private String operParam;
//
//    /**
//     * 返回参数
//     */
//    private String jsonResult;
//
//    /**
//     * 操作状态（0正常 1异常）
//     */
//    private String status;
//
//    /**
//     * 错误消息
//     */
//    private String errorMsg;
//
//    /**
//     * 操作时间
//     */
//    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
//    @OrderBy
//    private LocalDateTime operTime;
//
//
//}
