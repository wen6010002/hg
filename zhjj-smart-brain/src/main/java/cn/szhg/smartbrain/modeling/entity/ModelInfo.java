package cn.szhg.smartbrain.modeling.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.sql.Date;
import java.sql.Timestamp;

@Data
@TableName("model_info")
public class ModelInfo {
  private long id;
  private String modelCode;
  private String modelName;
  private String type;
  private long status;
  private String explanation;
  private Date buildTime;
  private String supervisionField;
  private String supervisionData;
  private String classicCase;
  private String img;
  private String buildDept;
  private String modelTableName;
  private Timestamp createTime;
  private Timestamp updateTime;
  private String updateBy;
  private String createBy;
  private long delFlag;
  private long version;
  private String ruleImg;
  private long expectedMinutes;
  private String coverCustoms;
}
