package cn.szhg.api.customsbusiness.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * todo
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("passenger_vehicle_info")
public class PassengerVehicleInfo implements Serializable {

  @TableField("ve_from")
  private String veFrom;

  @TableField("domestic_lisence_no")
  private String domesticLisenceNo;

  @TableField("ve_model")
  private String veModel;

  @TableField("ve_owner_name")
  private String veOwnerName;

  @TableField("ve_owner_career")
  private String veOwnerCareer;

  @TableField("ve_owner_no")
  private String veOwnerNo;

  @TableField("ve_owner_address")
  private String veOwnerAddress;

  @TableField("ve_type")
  private String veType;

  @TableField("ve_risk")
  private String veRisk;

  @TableField("remark")
  private String remark;
}
