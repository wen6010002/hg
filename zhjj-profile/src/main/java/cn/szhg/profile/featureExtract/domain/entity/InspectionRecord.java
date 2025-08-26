package cn.szhg.profile.featureExtract.domain.entity;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("head_manifest_exam") // 主表，用于 MP 基础操作（本例中主要用于字段引用）
public class InspectionRecord {

    private String ASSIGN_PERSON_CODE;
    private String ASSIGN_PERSON_NAME;
    private String ASSIGN_TIME;

    private String APE_PERSON_ID;
    private String APE_PERSON_NAME;
    private String APE_TIME;
    private String APE_DEPART_ID;
    private String APE_DEPART_NAME;

    private String MAN_CHK_PERSON1_CODE;
    private String MAN_CHK_PERSON1_NAME;
    private String MAN_CHK_PERSON2_CODE;
    private String MAN_CHK_PERSON2_NAME;
    private String MAN_CHK_TIME_START;
    private String MAN_CHK_DEPT_ID;
    private String MAN_CHK_DEPT_NAME;

    private String TRADE_CO;
    private String TRADE_NAME;

    private String OWNER_CODE;
    private String OWNER_NAME;

    private String AGENT_CODE;
    private String AGENT_NAME;

    private String VE_LICENSE_NO;
    private String DRIVER_ID;
    private String DRIVER_NAME;

    private String CM_CHECK_CUSTOMS_CODE;
    private String I_E_FLAG;
    private String ENTRY_ID;
    private String MAN_RESULT_TOTAL;
}