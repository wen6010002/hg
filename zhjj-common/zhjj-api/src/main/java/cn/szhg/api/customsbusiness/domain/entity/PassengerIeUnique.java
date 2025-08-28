package cn.szhg.api.customsbusiness.domain.entity;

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
public class PassengerIeUnique implements Serializable {

  private String id;

  private String customsName;

  private String locationName;

  private String flag;

  private String passId;

  private String passName;

  private String birthDate;

  private String certNo;

  private String certType;

  private Timestamp passTime;

  private String chkId;

  private Timestamp checkTime;

  private String isCaught;

  private String dutyDept;

  private String idFrom;

  private String uniquePassId;

  private long isRepeat;
}