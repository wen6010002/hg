package cn.szhg.smartbrain.modeling.vo.tariff;


import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * 商品低报价模型出参
 */
@Data
public class GoodDiffPriceVo implements Serializable {

    /** 报关单号*/
    @TableField(value = "entry_id")
    private String entryId;

    /** 创建时间*/
    @TableField(value = "create_time")
    private String createTime;

    @TableField(value = "full_proc_er")
    private String fullProcEr;

    @TableField(value = "rechk_comm")
    private String rechkComm;


    @TableField(value = "step_id")
    private String stepId;

    @TableField(value = "trade_name")
    private String tradeName;

    @TableField(value = "g_name")
    private String gName;

    @TableField(value = "g_model")
    private String gModel;

    @TableField(value = "qty")
    private String qty;

    @TableField(value = "usd_price")
    private String usdPrice;

    @TableField(value = "other_avg")
    private String otherAvg;

    @TableField(value = "tax_append")
    private String taxAppend;


    @TableField(value = "active")
    private Integer active;

    @TableField(value = "customs_code")
    private String customs_code;

    /** 处理人*/
    @TableField(value = "operator")
    private String operator;
}

