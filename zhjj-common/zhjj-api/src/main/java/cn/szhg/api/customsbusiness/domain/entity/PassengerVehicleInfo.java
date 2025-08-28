package cn.szhg.api.customsbusiness.domain.entity;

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
public class PassengerVehicleInfo implements Serializable {

  private String veFrom;

  private String domesticLisenceNo;

  private String veModel;

  private String veOwnerName;

  private String veOwnerCareer;

  private String veOwnerNo;

  private String veOwnerAddress;

  private String veType;

  private String veRisk;

  private String remark;
}
