package cn.szhg.api.customsbusiness.domain.entity;

import cn.hutool.core.date.DatePattern;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.sql.Timestamp;
import java.time.LocalDateTime;

/**
 * todo
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class PassengerVehicle implements Serializable {

  private String relId;

  private String licence;

  private String customsCode;

  private String flag;

  @JsonDeserialize(using = LocalDateTimeDeserializer.class)
  @JsonSerialize(using = LocalDateTimeSerializer.class)
  @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
  private LocalDateTime iETime;

  private String relType;

  private String classes;

  private String dutyDivision;

  private String dutyDept;

  private String inspectionInfoNo;

  private String departmentid;

  private long status;

  private String positionno;

  private long machineResult;

  private String machineNo;

  private String machineDesc;

  private String inspectionRecord;

  private String createuserid;

  private Timestamp createtime;

  private long enabled;

  private Timestamp updatetime;

  private String updateuserid;

  private long inspectionResult;

  private long opinion;

  private String otherdesc;

  private String carnumber;

  private String opusernumber;

  private String divisionname;

  private String portname;

  private String travelChkDeptName;

  private long inouttype;

  private String examobjectid;

  @JsonDeserialize(using = LocalDateTimeDeserializer.class)
  @JsonSerialize(using = LocalDateTimeSerializer.class)
  @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
  private Timestamp hitTime;

  @JsonDeserialize(using = LocalDateTimeDeserializer.class)
  @JsonSerialize(using = LocalDateTimeSerializer.class)
  @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
  private Timestamp assignTime;

  private String inspectionuser1Number;

  private String inspectionuser1Name;

  private String inspectionuser2Number;

  private String inspectionuser2Name;

  private String checkusernumber;

  private String checkusername;

  private String ctrlDepartment;

  private String ctrlPerson;

  private String ctrlObjectId;

  private String ctrlReq;

  private String inspectionUserFirst;

  private String inspectionUserSecond;

  private String chief;
}