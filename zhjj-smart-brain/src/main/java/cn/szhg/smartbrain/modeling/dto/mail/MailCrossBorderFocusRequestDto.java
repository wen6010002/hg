package cn.szhg.smartbrain.modeling.dto.mail;


import cn.szhg.smartbrain.modeling.dto.ModelHomeDto;
import lombok.Data;

@Data
public class MailCrossBorderFocusRequestDto extends ModelHomeDto {

    /** 邮件主体*/
    private String mailObject;

    /** 查验人*/
    private String checkMan;

    /** 查验人员查验次数 */
    private Integer mailCount;

    /** 集中度 */
    private Float concentration;

}

