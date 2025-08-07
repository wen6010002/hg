package cn.szhg.smartbrain.modeling.vo.politics;


import cn.szhg.smartbrain.modeling.vo.ModelHomeVo;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

/**
 * 出口管制实验室检测详情回参
 */
@Data
public class LaboratoryDetectionVo extends ModelHomeVo {


    /** 报关单号 */
    @TableField(value = "entry_id")
    private String entryId;


    /** 商品名称 */
    @TableField(value = "genral_name")
    private String genralName;

    /** 贸易国 */
    @TableField(value = "trade_country_cn")
    private String tradeCountryCn;

    /** 所属部门 */
    @TableField(value = "inspect_dept_name")
    private String inspectDeptName;

    /** 申报日期 */
    @TableField(value = "d_date")
    private String dDate;

    /** 检测人 */
    @TableField(value = "create_by_name")
    private String createByName;

    /** 检测机构 */
    @TableField(value = "test_org_name")
    private String testOrgName;

}

