package cn.szhg.profile.featureExtract.domain.constant;

import cn.szhg.profile.featureExtract.domain.entity.FieldMapping;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public final class FeatureExtractConstant {
    // 输出数据集的列名（与前端或导出格式对齐）
    public static final List<String> INSPECTION_COLUMN_HEADERS = Arrays.asList(
            "xCode", "xName", "time", "m_time", "personNo", "personName",
            "goods", "goodsCode", "department", "district", "IE_port", "veriNum", "eid"
    );

    public static final List<String> EXAMINATION_COLUMN_HEADERS = Arrays.asList(
            "xName", "xCode", "personNo", "personName",
            "examNum", "time", "m_time", "IE_port", "eid"
    );

    public static final List<String> AUDITION_COLUMN_HEADERS = Arrays.asList(
            "goods", "goodsCode", "personNo", "personName",
            "audiNum", "time", "m_time", "IE_port", "eid"
    );

    public static final List<String> INSPECTION_RANK_COLUMN_HEADERS = Arrays.asList(
            "xCode", "xName", "time", "m_time",
            "personNo", "personName", "goods", "goodsCode",
            "department", "district", "IE_port",
            "inspecNum", "veriNum", "veriRate", "eid"
    );
    public static final List<String> EXAMINATION_RANK_COLUMN_HEADERS = Arrays.asList(
            "xCode", "xName", "time", "m_time",
            "personNo", "personName", "goods", "goodsCode",
            "IE_port", "examNum", "eid"
    );

    public static final List<String> AUDITION_RANK_COLUMN_HEADERS = Arrays.asList(
            "xCode", "xName", "personNo", "personName",
            "goods", "goodsCode", "IE_port",
            "audiNum", "audiErrorNum", "audiRate",
            "time", "m_time", "eid"
    );







    // 字段映射：X 维度
    public static final Map<String, FieldMapping> X_FIELD_MAPPING = Map.of(
            "经营单位", new FieldMapping("TRADE_CO", "TRADE_NAME"),
            "货主单位", new FieldMapping("OWNER_CODE", "OWNER_NAME"),
            "申报单位", new FieldMapping("AGENT_CODE", "AGENT_NAME"),
            "车辆", new FieldMapping("VE_LICENSE_NO", "VE_LICENSE_NO"),
            "司机", new FieldMapping("DRIVER_ID", "DRIVER_NAME")
    );

    // 字段映射：P 维度（人员）
    public static final Map<String, FieldMapping> P_FIELD_MAPPING = Map.of(
            "派单人员", new FieldMapping("ASSIGN_PERSON_CODE", "ASSIGN_PERSON_NAME", "ASSIGN_TIME", "ASSIGN_DEPT_ID", "ASSIGN_DEPT_NAME", null),
            "审批科长", new FieldMapping("APE_PERSON_ID", "APE_PERSON_NAME", "APE_TIME", "APE_DEPART_ID", "APE_DEPART_NAME", null),
            "查验人员1", new FieldMapping("MAN_CHK_PERSON1_CODE", "MAN_CHK_PERSON1_NAME", "MAN_CHK_TIME_START", "MAN_CHK_DEPT_ID", "MAN_CHK_DEPT_NAME", null),
            "查验人员2", new FieldMapping("MAN_CHK_PERSON2_CODE", "MAN_CHK_PERSON2_NAME", "MAN_CHK_TIME_START", "MAN_CHK_DEPT_ID", "MAN_CHK_DEPT_NAME", null)
    );

    public static final Map<String, FieldMapping> PERSON_TYPE_MAP = Map.of(
            "初审", new FieldMapping("CHECK_PERSON1_CODE", "CHECK_FIRST_TIME", "CHECK_FIRST_RESULT"),
            "复审", new FieldMapping("CHECK_PERSON2_CODE", "CHECK_SECOND_TIME", "CHECK_SECOND_RESULT"),
            "科长审批", new FieldMapping("CHECK_CHIEF_CODE", "CHECK_CHIEF_DATE", "CHECK_CHIEF_RESULT")
    );
}
