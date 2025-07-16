package cn.szhg.smartbrain.modeling.entity.travel;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 物品处置模型实体
 */
@Data
@TableName("travel_goods_disposal_details")
public class GoodsHandleDetailEntity {

    /** 主键*/
    @TableId(type = IdType.ASSIGN_ID)
    private String id;

    /** 问题单号 */
    @TableField(value = "clue_id")
    private String clueId;

    /** 关区号 */
    @TableField(value = "customs_code")
    private String customsCode;

    /** 仓库名称 */
    @TableField(value = "warehouse")
    private String warehouse;

    /** 入库商品名称 */
    @TableField(value = "good_type_travel")
    private String goodTypeTravel;

    /** 入库时间 */
    @TableField(value = "in_warehouse_time")
    private String inWarehouseTime;

    /** 出库时间 */
    @TableField(value = "out_warehouse_time")
    private String outWarehouseTime;

    /** 旅客id+name */
    @TableField(value = "pass_id_name")
    private String passIdName;

    /** 官员编码 */
    @TableField(value = "examiner_code")
    private String examinerCode;

    /** 官员名称 */
    @TableField(value = "examiner")
    private String examiner;

    /** 官员部门 */
    @TableField(value = "examiner_dept")
    private String examinerDept;

    /** 出库类型 */
    @TableField(value = "ware_out_nature")
    private String wareOutNature;

    /** 税单状态 */
    @TableField(value = "tax_no")
    private String taxNo;

    /** 问题类型 */
    @TableField(value = "maybe_problem")
    private String maybeProblem;

    /** 旅客备案号 */
    @TableField(value = "pass_id")
    private String passId;

    /** 旅客名字 */
    @TableField(value = "pass_name")
    private String passName;

    /** 旅客生日 */
    @TableField(value = "birthday")
    private String birthday;

    /** 仓单号 */
    @TableField(value = "wrno")
    private String wrno;

    /** 旅客证件类型 */
    @TableField(value = "idtype_name")
    private String idtypeName;

    /** 旅客证件号 */
    @TableField(value = "idno")
    private String idno;

    /** 仓单备注 */
    @TableField(value = "remarks")
    private String remarks;

    /** 查验单号 */
    @TableField(value = "dc_id")
    private String dcId;

    /** 通行时间 */
    @TableField(value = "gen_time")
    private String genTime;

    /** 商品序号 */
    @TableField(value = "dc_g_no")
    private String dcGNo;

    /** 数量和单位 */
    @TableField(value = "qty")
    private String qty;

    /** 商品类型 */
    @TableField(value = "main_type")
    private String mainType;

    /** 旅检查验是否直接放行 */
    @TableField(value = "discharg_flag")
    private String dischargFlag;

    /** 物品申报状态 */
    @TableField(value = "decl_status")
    private String declStatus;

    /** 查验流程 */
    @TableField(value = "process")
    private String process;

    /** 旅检商品名称 */
    @TableField(value = "nlt_g_name")
    private String nltGName;

    /** 物品细类 */
    @TableField(value = "g_subcategory")
    private String gSubcategory;

    /** 物品类别代码 */
    @TableField(value = "g_category")
    private String gCategory;

    /** 物品类别 */
    @TableField(value = "category_name")
    private String categoryName;

    /** 物品备注 */
    @TableField(value = "note")
    private String note;

}

