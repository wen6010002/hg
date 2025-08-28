package cn.szhg.machine.consumer.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("entry_data")
public class EntryData {

    @JsonProperty("ENTRY_ID")
    private String entryId;

    @JsonProperty("ENTRY_STAIN_C")
    private String entryStainC;

    @JsonProperty("ACC_STAIN_C")
    private String accStainC;

    @JsonProperty("EXP_C")
    private String expC;

    @JsonProperty("FREIGHT_NO")
    private String freightNo;

    @JsonProperty("INSPECTOR_ID")
    private String inspectorId;

    @JsonProperty("HKID")
    private String hkid;

    @JsonProperty("TRANSPORT_ID")
    private String transportId;

    @JsonProperty("TRANSPORT_NAME")
    private String transportName;

    @JsonProperty("TRANSPORT_MODE")
    private String transportMode;

    @JsonProperty("AGENT_CODE")
    private String agentCode;

    @JsonProperty("DECL_NAME")
    private String declName;

    @JsonProperty("DECL_TRAF_MODE")
    private String declTraffMode;

    @JsonProperty("TRANSIT_CODE")
    private String transitCode;

    @JsonProperty("CUSTOMS_CODE")
    private String customsCode;

    @JsonProperty("LOAD_CODE")
    private String loadCode;

    @JsonProperty("LOAD_DATE")
    private String loadDate;

    @JsonProperty("UNLOAD_CODE")
    private String unloadCode;

    @JsonProperty("UNLOAD_DATE")
    private String unloadDate;

    @JsonProperty("PACK_NO")
    private Integer packNo;

    @JsonProperty("VOLUME")
    private String volume;

    @JsonProperty("GOODS_PRICE")
    private String goodsPrice;

    @JsonProperty("FREIGHT_COST")
    private String freightCost;

    @JsonProperty("GROSS_WT")
    private String grossWt;

    @JsonProperty("BRIEF_DESCRIPTION")
    private String briefDescription;

    @JsonProperty("MANIFEST_TRANSFER")
    private String manifestTransfer;


    @JsonProperty("FLAG")
    private String flag;

    @JsonProperty("OTH_TAX")
    private String othTax;

    @JsonProperty("RESERVE1")
    private String reserve1;

    @JsonProperty("RESERVE2")
    private String reserve2;

    @JsonProperty("RESERVE3")
    private String reserve3;

    @JsonProperty("RESERVE4")
    private String reserve4;

    @JsonProperty("RESERVE5")
    private String reserve5;

    @JsonProperty("EntryItem")
    private String entryItem;

    @JsonProperty("IMP_VAT")
    private String impVat;

    @JsonProperty("IncludeContainer")
    private String includeContainer;

    @JsonIgnore
    private LocalDateTime createTime;

}