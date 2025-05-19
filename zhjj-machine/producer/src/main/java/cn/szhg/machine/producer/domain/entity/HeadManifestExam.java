package cn.szhg.machine.producer.domain.entity;


import lombok.Data;

@Data
public class HeadManifestExam {
    private String entryId;
    private String inspectionRecordNo;
    private String manifestId;
    private String mrContaId;
    private String trafModeCn;
    private String iEFlag;
    private String iEDate;
    private String iEPortCn;
    private String declClearTime; // 注意：原字段是 declear_time，可能应为 declare_time？如果是拼写错误，请确认
    private String declPortCn;
    private String agentName;
    private String tradeName;
    private String veLicenseNoFull;
    private String checkFirstTime;
    private String checkFirstNotes;
    private String checkFirstResult;
    private String checkSecondTime;
    private String checkSecondNotes;
    private String checkSecondResult;
    private String checkPerson1Code;
    private String checkPerson2Code;
    private String checkChiefCode;
    private String checkChiefName;
    private String checkChiefDate;
    private String checkChiefNotes;
    private String checkChiefResult;
}
