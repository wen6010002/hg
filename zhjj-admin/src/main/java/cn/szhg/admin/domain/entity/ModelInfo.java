package cn.szhg.admin.domain.entity;

import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;
import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
@TableName(value = "model_info")
public class ModelInfo extends BaseEntity {
    private String modelCode;
    private String modelName;
    private String type;
    private Integer status;
    private String explanation;
    private LocalDate buildTime;
    private String supervisionField;
    private String supervisionData;
    private String classicCase;
    private String img;
    private String buildDept;
    private String modelTableName;
    private String ruleImg;
    private Integer expectedMinutes;
    private String coverCustoms;


}
