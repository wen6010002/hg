package cn.szhg.smartbrain.modeling.entity.tariff;



import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * 商品低报价模型实体
 */
@Data
@TableName("goods_lowprice_clue")
public class GoodDiffPriceEntity implements Serializable {

    /** 报关单号*/
    @TableField(value = "entry_id")
    private String entryId;

    /** 创建时间*/
    @TableField(value = "create_time")
    private String createTime;

    /** 审单人*/
    @TableField(value = "full_proc_er")
    private String fullProcEr;

    /** 审单备注*/
    @TableField(value = "rechk_comm")
    private String rechkComm;

    /** 审单id*/
    @TableField(value = "step_id")
    private String stepId;

    /** 经营单位*/
    @TableField(value = "trade_name")
    private String tradeName;

    /** 商品序号*/
    @TableField(value = "g_no")
    private String gNo;

    /** 商品名称*/
    @TableField(value = "g_name")
    private String gName;

    /** 商品规格*/
    @TableField(value = "g_model")
    private String gModel;

    /** 申报数量*/
    @TableField(value = "qty")
    private String qty;

    /** 美元总价*/
    @TableField(value = "usd_price")
    private String usdPrice;

    /** 申报价格*/
    @TableField(value = "other_avg")
    private String otherAvg;

    /** 均值*/
    @TableField(value = "tax_append")
    private String taxAppend;


    @TableField(value = "g_type")
    private String gType;

    @TableField(value = "usd_avg")
    private String usdAvg;

    @TableField(value = "exist")
    private String exist;

    @TableField(value = "active")
    private Integer active;

    @TableField(value = "customs_code")
    private String customsCode;
}

