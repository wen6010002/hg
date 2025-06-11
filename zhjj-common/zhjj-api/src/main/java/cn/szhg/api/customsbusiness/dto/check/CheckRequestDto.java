package cn.szhg.api.customsbusiness.dto.check;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CheckRequestDto implements Serializable {

    private String Id;

    private String id;

    private String conta_id;

    private String manfiest_id;

    private String model_code;

    private String record_no;

    private String trade_name;

    private String type;

    private String ve_license;

    private Integer res_key;
}
