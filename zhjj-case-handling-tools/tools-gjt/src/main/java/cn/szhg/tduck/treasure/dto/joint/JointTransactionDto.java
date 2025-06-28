//package cn.szhg.tduck.treasure.dto.joint;
//
//import cn.hutool.core.date.DatePattern;
//import com.alibaba.excel.annotation.ExcelProperty;
//import com.fasterxml.jackson.annotation.JsonFormat;
//import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
//import com.fasterxml.jackson.databind.annotation.JsonSerialize;
//import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
//import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
//import io.swagger.v3.oas.annotations.media.Schema;
//import lombok.Data;
//
//import java.math.BigDecimal;
//import java.text.Collator;
//import java.time.LocalDateTime;
//import java.util.Arrays;
//import java.util.List;
//import java.util.Locale;
//
//@Data
//public class JointTransactionDto {
//    /**
//     * 所属专案id
//     */
//    @Schema(description = "所属专案id")
//    private String caseId;
//
//
//    /**
//     * 姓名组
//     */
//    @Schema(description = "姓名组")
//    @ExcelProperty(value = "姓名组")
//    private String groupName;
//
//    /**
//     * 交易人A
//     */
//    @Schema(description = "交易人A")
//    @ExcelProperty(value = "交易人A")
//    private String name1;
//
//    /**
//     * 交易人B
//     */
//    @Schema(description = "交易人B")
//    @ExcelProperty(value = "交易人B")
//    private String name2;
//
//    private Integer count;
//
//    private String jointName;
//
//
//
//    /**
//     * 交易总金额
//     */
//    @Schema(description = "交易总金额")
//    @ExcelProperty(value = "交易总金额")
//    private BigDecimal tradeSumAmount;
//
//
//    /**
//     * 关系
//     */
//    @Schema(description = "关系")
//    @ExcelProperty(value = "关系")
//    private String relation;
//
//    /**
//     * 交易时间段开始
//     */
//    @Schema(description = "交易时间段开始")
//    @ExcelProperty(value = "交易时间段开始")
//    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
//    @JsonSerialize(using = LocalDateTimeSerializer.class)
//    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
//    private LocalDateTime tradingTimeSlotStart;
//
//    /**
//     * 交易时间段结束
//     */
//    @Schema(description = "交易时间段结束")
//    @ExcelProperty(value = "交易时间段结束")
//    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
//    @JsonSerialize(using = LocalDateTimeSerializer.class)
//    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
//    private LocalDateTime tradingTimeSlotEnd;
//
//    public void buildGroupName() {
//        String name = this.name1;
//        String counterParty = this.name2;
//        if (name != null && counterParty != null && !(name.isEmpty() || counterParty.isEmpty())){
//            String[] chineseArray = {name, counterParty};
//            Collator collator = Collator.getInstance(Locale.CHINA);
//            Arrays.sort(chineseArray, collator::compare);
//            this.groupName = String.join("-", chineseArray);
//        }
//
//    }
//
//
//}
