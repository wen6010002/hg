package cn.szhg.machine.consumer.domain.entity;//package cn.szhg.machine.producer.domain.entity;


import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;


@Data
@TableName("entry_data")
public class EntryData {

    private String entryId;

    private String entryStainC;

    private String accStainC;

    private String expC;

    private String freightNo;

    private String inspectorId;

    private String hkid;

    private String transportId;

    private String transportName;

    private String transportMode;

    private String agentCode;

    private String declName;

    private String declTraffMode;

    private String transitCode;

    private String customsCode;

    private String loadCode;

    private String loadDate;

    private String unloadCode;

    private String unloadDate;

    private Integer packNo;

    private String volume;

    private String goodsPrice;

    private String freightCost;

    private String grossWt;

    private String briefDescription;

    private String manifestTransfer;

    private String flag;

    private String othTax;

    private String reserve1;

    private String reserve2;

    private String reserve3;

    private String reserve4;

    private String reserve5;

    private String entryItem;

    private String impVat;

    private String includeContainer;
}
