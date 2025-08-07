package cn.szhg.api.customsbusiness.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.sql.Timestamp;

/**
 * todo
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("passenger_ie_unique")
public class PassengerIeUnique implements Serializable {

  @TableField("id")
  private String id;

  @TableField("customs_name")
  private String customsName;

  @TableField("location_name")
  private String locationName;

  @TableField("i_e_flag")
  private String flag;

  @TableField("pass_id")
  private String passId;

  @TableField("pass_name")
  private String passName;

  @TableField("birth_date")
  private String birthDate;

  @TableField("cert_no")
  private String certNo;

  @TableField("cert_type")
  private String certType;

  @TableField("pass_time")
  private Timestamp passTime;

  @TableField("chk_id")
  private String chkId;

  @TableField("check_time")
  private Timestamp checkTime;

  @TableField("is_caught")
  private String isCaught;

  @TableField("duty_dept")
  private String dutyDept;

  @TableField("id_from")
  private String idFrom;

  @TableField("unique_pass_id")
  private String uniquePassId;

  @TableField("is_repeat")
  private long isRepeat;
}