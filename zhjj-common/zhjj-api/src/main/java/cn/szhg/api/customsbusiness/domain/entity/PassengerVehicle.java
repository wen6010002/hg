package cn.szhg.api.customsbusiness.domain.entity;

import cn.hutool.core.date.DatePattern;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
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

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("passenger_vehicle")
public class PassengerVehicle implements Serializable {

  @TableField("REL_ID")
  private String relId;

  @TableField("DOMESTIC_LISENCE_NO")
  private String licence;

  @TableField("CUSTOMS_CODE")
  private String customsCode;

  @TableField("I_E_FLAG")
  private String iEFlag;

  @TableField("I_E_TIME")
  @JsonDeserialize(using = LocalDateTimeDeserializer.class)
  @JsonSerialize(using = LocalDateTimeSerializer.class)
  @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
  private LocalDateTime iETime;

  @TableField("REL_TYPE")
  private String relType;

  @TableField("CLASSES")
  private String classes;

  @TableField("DUTY_DIVISION")
  private String dutyDivision;

  @TableField("DUTY_DEPT")
  private String dutyDept;

  @TableField("INSPECTIONINFONO")
  private String inspectionInfoNo;

  @TableField("DEPARTMENTID")
  private String departmentid;

  @TableField("STATUS")
  private long status;

  @TableField("POSITIONNO")
  private String positionno;

  @TableField("MACHINERESULT")
  private long machineResult;

  @TableField("MACHINENO")
  private String machineNo;

  @TableField("MACHINEDESC")
  private String machineDesc;

  @TableField("INSPECTIONRECORD")
  private String inspectionRecord;

  @TableField("CREATEUSERID")
  private String createuserid;

  @TableField("CREATETIME")
  private Timestamp createtime;

  @TableField("ENABLED")
  private long enabled;

  @TableField("UPDATETIME")
  private Timestamp updatetime;

  @TableField("UPDATEUSERID")
  private String updateuserid;

  @TableField("INSPECTIONRESULT")
  private long inspectionResult;

  @TableField("OPINION")
  private long opinion;

  @TableField("OTHERDESC")
  private String otherdesc;

  @TableField("CARNUMBER")
  private String carnumber;

  @TableField("OPUSERNUMBER")
  private String opusernumber;

  @TableField("FLAG")
  private long flag;

  @TableField("DIVISIONNAME")
  private String divisionname;

  @TableField("PORTNAME")
  private String portname;

  @TableField("DEPARTMENTNAME")
  private String departmentname;

  @TableField("INOUTTYPE")
  private long inouttype;

  @TableField("EXAMOBJECTID")
  private String examobjectid;

  @TableField("HITTIME")
  @JsonDeserialize(using = LocalDateTimeDeserializer.class)
  @JsonSerialize(using = LocalDateTimeSerializer.class)
  @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
  private Timestamp hitTime;

  @TableField("ASSIGNTIME")
  @JsonDeserialize(using = LocalDateTimeDeserializer.class)
  @JsonSerialize(using = LocalDateTimeSerializer.class)
  @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
  private Timestamp assignTime;

  @TableField("INSPECTIONUSER1NUMBER")
  private String inspectionuser1Number;

  @TableField("INSPECTIONUSER1NAME")
  private String inspectionuser1Name;

  @TableField("INSPECTIONUSER2NUMBER")
  private String inspectionuser2Number;

  @TableField("INSPECTIONUSER2NAME")
  private String inspectionuser2Name;

  @TableField("CHECKUSERNUMBER")
  private String checkusernumber;

  @TableField("CHECKUSERNAME")
  private String checkusername;

  @TableField("CTRL_DEPARTMENT")
  private String ctrlDepartment;

  @TableField("CTRL_PERSON")
  private String ctrlPerson;

  @TableField("CTRL_OBJECT_ID")
  private String ctrlObjectId;

  @TableField("CTRL_REQ")
  private String ctrlReq;

  @TableField(exist = false)
  private String inspectionUserFirst;

  @TableField(exist = false)
  private String inspectionUserSecond;

  @TableField(exist = false)
  private String chief;
}