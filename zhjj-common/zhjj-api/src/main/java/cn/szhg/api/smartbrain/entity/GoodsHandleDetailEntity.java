package cn.szhg.api.smartbrain.entity;


import lombok.Data;

import java.io.Serializable;


/**
 * 物品处置模型实体
 */
@Data
public class GoodsHandleDetailEntity implements Serializable {

    /** 主键*/
    private String id;

    /** 问题单号 */
    private String clueId;

    /** 关区号 */
    private String customsCode;

    /** 仓库名称 */
    private String warehouse;

    /** 入库商品名称 */
    private String goodTypeTravel;

    /** 入库时间 */
    private String inWarehouseTime;

    /** 出库时间 */
    private String outWarehouseTime;

    /** 旅客id+name */
    private String passIdName;

    /** 官员编码 */
    private String examinerCode;

    /** 官员名称 */
    private String examiner;

    /** 官员部门 */
    private String examinerDept;

    /** 出库类型 */
    private String wareOutNature;

    /** 税单状态 */
    private String taxNo;

    /** 问题类型 */
    private String maybeProblem;

    /** 旅客备案号 */
    private String passId;

    /** 旅客名字 */
    private String passName;

    /** 旅客生日 */
    private String birthday;

    /** 仓单号 */
    private String wrno;

    /** 旅客证件类型 */
    private String idtypeName;

    /** 旅客证件号 */
    private String idno;

    /** 仓单备注 */
    private String remarks;

    /** 查验单号 */
    private String dcId;

    /** 通行时间 */
    private String genTime;

    /** 商品序号 */
    private String dcGNo;

    /** 数量和单位 */
    private String qty;

    /** 商品类型 */
    private String mainType;

    /** 旅检查验是否直接放行 */
    private String dischargFlag;

    /** 物品申报状态 */
    private String declStatus;

    /** 查验流程 */
    private String process;

    /** 旅检商品名称 */
    private String nltGName;

    /** 物品细类 */
    private String gSubcategory;

    /** 物品类别代码 */
    private String gCategory;

    /** 物品类别 */
    private String categoryName;

    /** 物品备注 */
    private String note;

}

