package cn.szhg.smartbrain.modeling.entity;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDateTime;

@Data
@TableName("model_info")
public class ModelInfo {
    private Long id;
    private String modelCode;
    private String modelName;
    private String type;
    private Long status;
    private String explanation;
    private LocalDateTime buildTime;
    private String supervisionField;
    private String supervisionData;
    private String classicCase;
    private String img;
    private String buildDept;
    private String modelTableName;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String updateBy;
    private String createBy;
    @TableLogic(value = "0", delval = "1")
    private Integer delFlag;
    private Integer version;
    private Integer expectedMinutes;
    private String coverCustoms;
}
