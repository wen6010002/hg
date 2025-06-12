package cn.szhg.api.customsbusiness.dto.check;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CheckSplashedRequestDto implements Serializable {

    private String entryId;

    private String contaId;

    private String manfiestId;

    private String modelCode;

    private String recordNo;

    private String tradeName;

    private String type;

    private String veLicense;

    private String mId;

    private Integer resKey;
}
