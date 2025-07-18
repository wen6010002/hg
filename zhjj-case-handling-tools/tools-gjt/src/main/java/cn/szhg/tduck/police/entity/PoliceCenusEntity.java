//package cn.szhg.tduck.police.entity;
//
//
//import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
//import com.alibaba.excel.annotation.ExcelProperty;
//import com.alibaba.excel.annotation.format.DateTimeFormat;
//import com.alibaba.excel.annotation.write.style.ColumnWidth;
//import com.baomidou.mybatisplus.annotation.*;
//import io.swagger.v3.oas.annotations.media.Schema;
//import lombok.*;
//import lombok.experimental.Accessors;
//import lombok.experimental.FieldNameConstants;
//
//import java.time.LocalDate;
//import java.util.regex.Pattern;
//
//@Schema(description = "公安部户籍信息对象")
//@Data
//@TableName("POLICE_CENSUS")
//@FieldNameConstants
//@NoArgsConstructor
//@AllArgsConstructor
//@ExcelIgnoreUnannotated
//@Accessors(chain = true)
//public class PoliceCenusEntity {
//    @Schema(description = "主键id")
//    @TableId(type = IdType.ASSIGN_ID)
//    private String id;
//
//    @ExcelProperty(value = "姓名")
//    @Schema(description = "姓名")
//    private String name;
//
//    @ExcelProperty(value = "性别")
//    @Schema(description = "性别")
//    private String gender;
//
//    @ExcelProperty(value = "身份证号")
//    @ColumnWidth(20)
//    @Schema(description = "公民身份号码")
//    private String idNumber;
//
//    @ExcelProperty(value = "民族")
//    @Schema(description = "民族")
//    private String ethnicity;
//
//    @ExcelProperty(value = "出生日期")
//    @ColumnWidth(12)
//    @Schema(description = "出生日期")
//    private String birthDate;
//
//    @ExcelProperty(value = "曾用名")
//    @Schema(description = "曾用名")
//    private String formerName;
//
//    @ExcelProperty(value = "籍贯")
//    @Schema(description = "籍贯")
//    private String nativePlace;
//
//    @ExcelProperty(value = "身高")
//    @Schema(description = "身高（厘米）")
//    private Integer height;
//
//    @ExcelProperty(value = "职业")
//    @Schema(description = "职业")
//    private String occupation;
//
//    @ExcelProperty(value = "户籍地区划")
//    @ColumnWidth(18)
//    @Schema(description = "户籍所在地行政区划代码")
//    private String householdDivision;
//
//    @ExcelProperty(value = "籍贯国家")
//    @Schema(description = "籍贯所属国家")
//    private String nativeCountry;
//
//    @ExcelProperty(value = "出生地区划")
//    @Schema(description = "出生地行政区划代码")
//    private String birthDivision;
//
//    @ExcelProperty(value = "出生地国家/地区")
//    @Schema(description = "出生地所属国家/地区")
//    private String birthCountry;
//
//    @ExcelProperty(value = "兵役情况")
//    @Schema(description = "兵役状况")
//    private String militaryServiceStatus;
//
//    @ExcelProperty(value = "死亡日期")
//    @Schema(description = "死亡日期（如适用）")
//    private String deathDate;
//
//    @ExcelProperty(value = "文化程度")
//    @Schema(description = "文化程度")
//    private String educationLevel;
//
//    @ExcelProperty(value = "婚姻状况")
//    @Schema(description = "婚姻状况")
//    private String maritalStatus;
//
//    @ExcelProperty(value = "户籍地")
//    @Schema(description = "户籍详细地址")
//    private String householdAddress;
//
//    @ExcelProperty(value = "人员状态")
//    @Schema(description = "人员状态（正常/注销等）")
//    private String personStatus;
//
//    @ExcelProperty(value = "从业单位")
//    @Schema(description = "现工作单位")
//    private String employer;
//
//    @ExcelProperty(value = "照片")
//    @Schema(description = "证件照Base64编码")
//    private String photoBase64;
//
//    @Schema(description = "文件ID")
//    private String fileId;
//
//    @Schema(description = "专案ID")
//    private String caseId;
//
//    @Schema(description = "创建时间")
//    @TableField(fill = FieldFill.INSERT)
//    private LocalDate createTime;
//
//    @Schema(description = "更新时间")
//    @TableField(fill = FieldFill.INSERT_UPDATE)
//    private LocalDate updateTime;
//
//    @Schema(description = "创建人")
//    private String createBy;
//
//    @Schema(description = "更新人")
//    private String updateBy;
//    /**
//     * 0表示删除，1表示不删除
//     */
//    /*@Schema(description = "删除标志")
//    private Integer del_flag;*/
//}
