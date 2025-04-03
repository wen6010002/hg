package cn.szhg.tduck.treasure.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * LicenseVO
 *
 * @author WuChaoRun
 * @createTime 2024/4/8 09:30:33
 */
@Data
@Schema(description = "授权信息")
public class LicenseVO {
    @Schema(
            title = "code",
            description = "授权日期或者授权码",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String code;
}
