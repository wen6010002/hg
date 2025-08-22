package cn.szhg.profile.featureExtract.domain.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum PersonType {
    派单人员(
        "ASSIGN_PERSON_CODE",
        "ASSIGN_PERSON_NAME",
        "ASSIGN_TIME",
        "ASSIGN_DEPT_ID",
        "ASSIGN_DEPT_NAME"
    ),
    审批科长(
        "APE_PERSON_ID",
        "APE_PERSON_NAME",
        "APE_TIME",
        "APE_DEPART_ID",
        "APE_DEPART_NAME"
    ),
    查验人员1(
        "MAN_CHK_PERSON1_CODE",
        "MAN_CHK_PERSON1_NAME",
        "MAN_CHK_TIME_START",
        "MAN_CHK_DEPT_ID",
        "MAN_CHK_DEPT_NAME"
    ),
    查验人员2(
        "MAN_CHK_PERSON2_CODE",
        "MAN_CHK_PERSON2_NAME",
        "MAN_CHK_TIME_START",
        "MAN_CHK_DEPT_ID",
        "MAN_CHK_DEPT_NAME"
    );

    private final String code;
    private final String name;
    private final String time;
    private final String deptCode;
    private final String deptName;
}