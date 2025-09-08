package cn.szhg.tduck.personnel.entity;


import cn.hutool.core.date.DatePattern;
import cn.hutool.core.util.HashUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 同住址
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("personnel_information")
public class PersonnelInformation {
  /**
   * 主键ID
   */
  private String id;
  /**
   *  姓名
   */
  private String name;

  /**
   *  性别
   */
  private String sex;

  /**
   *  出生日期
   */
  @JsonDeserialize(using = LocalDateTimeDeserializer.class)
  @JsonSerialize(using = LocalDateTimeSerializer.class)
  @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
  private LocalDateTime birthDate;

  /**
   *  身份证号
   */
  private String idCard;

  /**
   *  民族
   */
  private String nation;

  /**
   *  籍贯
   */
  private String nativePlace;

  /**
   *  户籍地
   */
  private String householdRegistration;

  /**
   *  曾用名
   */
  private String formerName;

  /**
   *  年龄
   */
  private long age;

  /**
   *  身高
   */
  private long height;

  /**
   *  职业
   */
  private String job;

  /**
   *  文化程度
   */
  private String education;

  /**
   *  人员状态
   */
  private String personelStatus;

  /**
   * 籍贯国家
   */
  private String country;

  /**
   *  从业单位
   */
  private String employUnit;

  /**
   *  与户主关系
   */
  private String relationshipWithHouseholrHead;

  /**
   *  户籍地区划
   */
  private String householdLocation;

  /**
   *  出生地国家/地区
   */
  private String birthCounty;

  /**
   *  出生地区划
   */
  private String birthLocation;

  /**
   *  婚姻状况
   */
  private String maritalStatus;

  /**
   *  兵役状况
   */
  private String militaryStatus;

  /**
   *  照片
   */
  private String image;

  /**
   *  死亡时间
   */
  @JsonDeserialize(using = LocalDateTimeDeserializer.class)
  @JsonSerialize(using = LocalDateTimeSerializer.class)
  @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
  private LocalDateTime deathDate;

  /**
   * 哈希值-mix算法
   */
  private Long hashMix;



  public Long getHashMix(){
    if(ObjectUtil.isNull(this.hashMix)){
      return HashUtil.mixHash(this.householdRegistration+this.country);
    }
    return this.hashMix;
  }

}
