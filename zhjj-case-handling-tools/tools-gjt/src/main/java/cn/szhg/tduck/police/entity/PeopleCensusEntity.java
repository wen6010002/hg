package cn.szhg.tduck.police.entity;


import cn.szhg.tduck.common.entity.TreasureBaseEntity;
import cn.szhg.tduck.common.util.LocalDateTimeDeserializer1;
import cn.szhg.tduck.common.util.LocalDateTimeSerializer1;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import lombok.experimental.FieldNameConstants;

import java.time.LocalDateTime;

@Schema(description = "关机通公安部人员信息查询")
@Data
@FieldNameConstants
@NoArgsConstructor
@AllArgsConstructor
@ExcelIgnoreUnannotated
@TableName("PERSON_INFO")
@Accessors(chain=true)
@EqualsAndHashCode(callSuper = false)
public class PeopleCensusEntity extends TreasureBaseEntity<PeopleCensusEntity> {

    private static final long serialVersionUID = 1L;
    /**
     * 人员姓名
     */
    @Schema(description = "姓名")
    @ExcelProperty(value = "姓名")
    private String name;

    /**
     * 性别
     */
    @Schema(description = "性别")
    @ExcelProperty(value = "性别")
    private String sex;


    /**
     * 身份证号
     */
    @Schema(description = "身份证号")
    @ExcelProperty(value = "身份证号")
    private String identityCard;

    /**
     * 出生日期
     */
    @Schema(description = "出生日期")
    @ExcelProperty(value = "出生日期")
    private  String birthday;


    /**
     * 曾用名
     */
    @Schema(description = "曾用名")
    @ExcelProperty(value = "曾用名")
    private String userdName;

    /**
     * 籍贯
     */
    @Schema(description = "籍贯")
    @ExcelProperty(value = "籍贯")
    private String nativePlace;

    /**
     * 身高
     */
    @Schema(description = "身高")
    @ExcelProperty(value = "身高")
    private String height;

    @Schema(description = "职业")
    @ExcelProperty(value = "职业")
    private  String workjob;


    /**
     * 户籍地划分
     */
    @Schema(description = "户籍地划分")
    @ExcelProperty(value = "户籍地划分")
    private String householdPlace;


    /**
     *籍贯国家
     */
    @Schema(description = "籍贯国家")
    @ExcelProperty(value = "籍贯国家")
    private String nativeCountry;

    /**
     * 出生地区划
     */
    @Schema(description = "出生地区划")
    @ExcelProperty(value = "出生地区划")
    private String birthPlace;

    /**
     * 兵役情况
     */
    @Schema(description ="兵役情况")
    @ExcelProperty(value = "兵役情况")
    private String militaryService;

    /**
     * 死亡日期
     */
    @Schema(description = "死亡日期")
    @ExcelProperty(value = "死亡日期")
    private String deadDate;

    /**
     * 文化程度
     */
    @Schema(description = "文化程度")
    @ExcelProperty(value = "文化程度")
    private String culture;

    /**
     * 婚姻状况
     */
    @Schema(description = "婚姻状况")
    @ExcelProperty(value = "婚姻状况")
    private String maritalStatus;

    /**
     * 户籍地
     */
    @Schema(description = "户籍地")
    @ExcelProperty(value = "户籍地")
    private String household;

    /**
     * 人员状态
     */
    @Schema(description = "人员状态")
    @ExcelProperty(value = "人员状态")
    private String status;

    /**
     * 从业单位
     */
    @Schema(description = "从业单位")
    @ExcelProperty(value = "从业单位")
    private String workUnit;

    /**
     * 照片
     */
    @Schema(description = "照片")
    @ExcelProperty(value = "照片")
    private String image;

    /**
     * 来源id(文件id)
     */
    @Schema(description = "来源id(文件id)")
    private String sourceId;

    /**
     * 所属专案id
     */
    @Schema(description = "所属专案id")
    private String caseId;

    /**
     * 创建时间2
     **/
    @Schema(title = "createTime1", description = "创建时间1")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss.SSSSSS")
    @JsonDeserialize(using = LocalDateTimeDeserializer1.class)
    @JsonSerialize(using = LocalDateTimeSerializer1.class)
    private LocalDateTime createTime1;


}
