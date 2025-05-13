package cn.szhg.tduck.police.vo;


import cn.szhg.tduck.police.entity.PeopleCensusEntity;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Schema(description = "关纪通户籍信息对象-数据重复对象")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ExcelIgnoreUnannotated
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
public class PeopleRepeatVo {

    /**
     * 主键ID
     */
    private String id;

    @Schema(description = "姓名")
    @ExcelProperty(value = "姓名")
    private String name;

    @Schema(description = "性别")
    @ExcelProperty(value = "性别")
    private String sex;

    @Schema(description = "身份证")
    @ExcelProperty(value = "身份证")
    private String IdentityCard;

    @Schema(description = "出生日期")
    @ExcelProperty(value = "出生日期")
    private String birthDay;

    @Schema(description = "曾用名")
    @ExcelProperty(value = "曾用名")
    private String userdName;

    @Schema(description = "籍贯")
    @ExcelProperty(value = "籍贯")
    private String nativePlace;

    @Schema(description = "身高")
    @ExcelProperty(value = "身高")
    private String height;

    @Schema(description = "职业")
    @ExcelProperty(value = "职业")
    private String workjob;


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
     * 请求参数 排序相关 { orderByColumn：column，isAsc：ascending}
     */
    @Schema(description = "请求参数,可以是排序相关 { orderByColumn：column，isAsc：ascending}，或者时间范围{createTimeStart:'2021-01-01',createTimeEnd:'2021-02-03'}等等")
    @JsonIgnore
    private Map<String, Object> params;

    @JsonIgnore
    public Map<String, Object> getParams() {
        if (params == null) {
            params = new HashMap<>(16);
        }
        return params;
    }

    /**
     * 子人物
     */
    private List<PeopleCensusEntity> children;





}
