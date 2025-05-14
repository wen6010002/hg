package cn.szhg.tduck.police.entity;


import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.Accessors;
import lombok.experimental.FieldNameConstants;

import java.time.LocalDate;

@Schema(description = "公安部户籍信息对象")
@Data
@TableName("POLICE_CENSUS")
@FieldNameConstants
@NoArgsConstructor
@AllArgsConstructor
@ExcelIgnoreUnannotated
@Accessors(chain = true)
public class PoliceCenusEntity {
    @Schema(description = "主键id")
    @TableId(type = IdType.ASSIGN_ID)
    private String id;

    @ExcelProperty("姓名")
    @Schema(description = "姓名")
    private String name;

    @ExcelProperty("性别")
    @Schema(description = "性别")
    private String gender;

    @ExcelProperty("身份证号")
    @ColumnWidth(20)
    @Schema(description = "公民身份号码")
    private String idNumber;

    @ExcelProperty("民族")
    @Schema(description = "民族")
    private String ethnicity;

    @ExcelProperty("出生日期")
    @ColumnWidth(12)
    @Schema(description = "出生日期")
    private LocalDate birthDate;

    @ExcelProperty("曾用名")
    @Schema(description = "曾用名")
    private String formerName;

    @ExcelProperty("籍贯")
    @Schema(description = "籍贯")
    private String nativePlace;

    @ExcelProperty("身高")
    @Schema(description = "身高（厘米）")
    private Integer height;

    @ExcelProperty("职业")
    @Schema(description = "职业")
    private String occupation;

    @ExcelProperty("户籍地区划")
    @ColumnWidth(18)
    @Schema(description = "户籍所在地行政区划代码")
    private String householdDivision;

    @ExcelProperty("籍贯国家")
    @Schema(description = "籍贯所属国家")
    private String nativeCountry;

    @ExcelProperty("出生地区划")
    @Schema(description = "出生地行政区划代码")
    private String birthDivision;

    @ExcelProperty("出生地国家/地区")
    @Schema(description = "出生地所属国家/地区")
    private String birthCountry;

    @ExcelProperty("兵役情况")
    @Schema(description = "兵役状况")
    private String militaryServiceStatus;

    @ExcelProperty("死亡日期")
    @Schema(description = "死亡日期（如适用）")
    private LocalDate deathDate;

    @ExcelProperty("文化程度")
    @Schema(description = "文化程度")
    private String educationLevel;

    @ExcelProperty("婚姻状况")
    @Schema(description = "婚姻状况")
    private String maritalStatus;

    @ExcelProperty("户籍地")
    @Schema(description = "户籍详细地址")
    private String householdAddress;

    @ExcelProperty("人员状态")
    @Schema(description = "人员状态（正常/注销等）")
    private String personStatus;

    @ExcelProperty("从业单位")
    @Schema(description = "现工作单位")
    private String employer;

    @ExcelProperty("照片")
    @Schema(description = "证件照Base64编码")
    private String photoBase64;

    @Schema(description = "文件ID")
    private String fileId;

    @Schema(description = "专案ID")
    private String caseId;

    @Schema(description = "创建时间")
    @TableField(fill = FieldFill.INSERT)
    private LocalDate createTime;

    @Schema(description = "更新时间")
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDate updateTime;

    @Schema(description = "创建人")
    private String createBy;

    @Schema(description = "更新人")
    private String updateBy;
    /**
     * 0表示删除，1表示不删除
     */
    @Schema(description = "删除标志")
    private Integer del_flag;
}