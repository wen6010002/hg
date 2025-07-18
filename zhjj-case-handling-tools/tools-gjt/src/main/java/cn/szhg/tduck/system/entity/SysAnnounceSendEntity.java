//package cn.szhg.tduck.system.entity;
//
//import cn.szhg.tduck.common.entity.SysBaseEntity;
//import com.baomidou.mybatisplus.annotation.TableName;
//import com.fasterxml.jackson.annotation.JsonFormat;
//
//import lombok.Data;
//import lombok.EqualsAndHashCode;
//import org.springframework.format.annotation.DateTimeFormat;
//
//import java.time.LocalDateTime;
//
///**
// * @author ZHIMENG
// * @Description: 用户通告阅读标记表
// */
//@Data
//@TableName("sys_announcement_send")
//@EqualsAndHashCode(callSuper = false)
//public class SysAnnounceSendEntity extends SysBaseEntity<SysAnnounceSendEntity> {
//
//    private static final long serialVersionUID = 1L;
//
//    /**
//     * 通告id
//     */
//    private String anntId;
//    /**
//     * 用户id
//     */
//    private String userId;
//    /**
//     * 阅读状态（0未读,1已读）
//     */
//    private String readFlag;
//    /**
//     * 阅读时间
//     */
//    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
//    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
//    private LocalDateTime readTime;
//
//
//}
