package cn.szhg.api.customsbusiness.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.sql.Timestamp;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("passenger_vehicle")
public class PassengerVehicle {

  @TableField("REL_ID")
  private String relId;

  @TableField("DOMESTIC_LISENCE_NO")
  private String domesticLisenceNo;

  @TableField("CUSTOMS_CODE")
  private String customsCode;

  @TableField("I_E_FLAG")
  private String iEFlag;

  @TableField("I_E_TIME")
  private Timestamp iETime;

  @TableField("REL_TYPE")
  private String relType;

  @TableField("CLASSES")
  private String classes;

  @TableField("DUTY_DIVISION")
  private String dutyDivision;

  @TableField("DUTY_DEPT")
  private String dutyDept;

  @TableField("INSPECTIONINFONO")
  private String inspectioninfono;

  @TableField("DEPARTMENTID")
  private String departmentid;

  @TableField("STATUS")
  private long status;

  @TableField("POSITIONNO")
  private String positionno;

  @TableField("MACHINERESULT")
  private long machineresult;

  @TableField("MACHINENO")
  private String machineno;

  @TableField("MACHINEDESC")
  private String machinedesc;

  @TableField("INSPECTIONRECORD")
  private String inspectionrecord;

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
  private long inspectionresult;

  @TableField("OPINION")
  private long opinion;

  @TableField("OTHERDESC")
  private String otherdesc;

  @TableField("CUSTOMSCODE")
  private String customscode;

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
  private Timestamp hittime;

  @TableField("ASSIGNTIME")
  private Timestamp assigntime;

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
  private String inspectionuserFirst;

  @TableField(exist = false)
  private String inspectionuserSecond;

  @TableField(exist = false)
  private String chief;
}