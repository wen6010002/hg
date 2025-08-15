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
@TableName("accommodation")
@AllArgsConstructor
@NoArgsConstructor
public class Accommodation {
  /**
   * 主键ID
   */
  private String id;

  /**
   * 姓名
   */
  private String name;

  /**
   * 性别
   */
  private String sex;

  /**
   * 民族
   */
  private String nation;

  /**
   * 出生日期
   */
  @JsonDeserialize(using = LocalDateTimeDeserializer.class)
  @JsonSerialize(using = LocalDateTimeSerializer.class)
  @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
  private LocalDateTime birthDate;

  /**
   * 证件类型
   */
  private String type;

  /**
   * 身份证号码
   */
  private String idCard;

  /**
   * 旅店代码
   */
  private String hotelCode;

  /**
   * 省级名称
   */
  private String province;

  /**
   * 房间号码
   */
  private String room;

  /**
   * 入住时间
   */
  @JsonDeserialize(using = LocalDateTimeDeserializer.class)
  @JsonSerialize(using = LocalDateTimeSerializer.class)
  @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
  private LocalDateTime checkInTime;

  /**
   * 离店时间
   */
  @JsonDeserialize(using = LocalDateTimeDeserializer.class)
  @JsonSerialize(using = LocalDateTimeSerializer.class)
  @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
  private LocalDateTime checkOutTime;

  /**
   * 旅店联系号码
   */
  private String hotelContact;

  /**
   * 旅店名称
   */
  private String hotelName;

  /**
   * 旅店区划
   */
  private String hotelZoning;

  /**
   * 户籍地区划
   */
  private String householdZoning;

  /**
   * 户籍地详情
   */
  private String householdDetail;

  /**
   * 旅店地址
   */
  private String hotelAddress;

  /**
   * 照片
   */
  private String image;
  /**
   * 哈希值-mix算法
   */
  private Long hashMix;



  public Long getHashMix(){
    if(ObjectUtil.isNull(this.hashMix)){
      return HashUtil.mixHash(this.hotelCode+this.room);
    }
    return this.hashMix;
  }

  public boolean hasTimeIntersection(Accommodation other) {
    // 检查必要字段是否存在
    if (this.checkInTime == null || this.checkOutTime == null ||
            other.checkInTime == null || other.checkOutTime == null) {
      return false;
    }

    // 判断两个时间区间是否有交集
    // 交集条件：max(开始时间1, 开始时间2) < min(结束时间1, 结束时间2)
    LocalDateTime maxCheckIn = this.checkInTime.isAfter(other.checkInTime)
            ? this.checkInTime : other.checkInTime;
    LocalDateTime minCheckOut = this.checkOutTime.isBefore(other.checkOutTime)
            ? this.checkOutTime : other.checkOutTime;

    return maxCheckIn.isBefore(minCheckOut);
  }


}
