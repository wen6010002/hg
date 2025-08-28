package cn.szhg.tduck.treasure.entity.manage;

import cn.szhg.tduck.common.entity.TreasureBaseEntity;
import cn.szhg.tduck.framework.excel.annotation.ExcelImport;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.TableName;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import lombok.experimental.FieldNameConstants;

import java.io.Serial;
import java.util.Objects;

/**
 * 关纪通-银行账号管理对象 treasure_account
 *
 * @author tduck
 * @date 2024-03-25 14:05:53
 */
@Schema(description = "关纪通-银行账号管理对象")
@Data
@FieldNameConstants
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@ExcelIgnoreUnannotated
@TableName("treasure_account")
public class TreasureAccountEntity extends TreasureBaseEntity<TreasureAccountEntity> {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 名称
     */
    @Schema(description = "名称")
    @ExcelProperty(value = "名称", index =1)
    @ExcelImport(value = "名称")
    private String name;
    /**
     * 开户行名称
     */
    @Schema(description = "开户行名称")
    @ExcelProperty(value = "反馈单位", index = 0)
    @ExcelImport(value = "反馈单位")
    private String bankName;
    /**
     * 银行账号
     */
    @Schema(description = "银行账号")
    @ExcelProperty(value = "银行账号", index = 2)
    @ExcelImport(value = "银行账号")
    private String accountNumber;


    /**
     * 银行卡号
     */
    @Schema(description = "银行卡号")
    @ExcelProperty(value = "银行卡号", index = 3)
    @ExcelImport(value = "银行卡号")
    private String cardNumber;

    /**证件号码
     *
     */
    @Schema(description = "证件号码")
    @ExcelProperty(value = "证件号码", index = 4)
    @ExcelImport(value = "证件号码")
    private String idCard;


    /**
     * 备注
     */
    @Schema(description = "备注")
    @ExcelProperty(value = "备注", index = 5)
    @ExcelImport(value = "备注")
    private String remarks;

    /**
     * 状态
     */
    @Schema(description = "状态")
    private String status;

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        TreasureAccountEntity account = (TreasureAccountEntity) o;
        return Objects.equals(name, account.name) &&
                Objects.equals(accountNumber, account.accountNumber) &&
                Objects.equals(cardNumber, account.cardNumber)&&
                Objects.equals(idCard, account.idCard)&&
                Objects.equals(bankName,account.bankName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, bankName,accountNumber, cardNumber,idCard);
    }
}
