package cn.szhg.profile.featureExtract.domain.entity;

import cn.szhg.profile.featureExtract.domain.enums.IEPort;
import cn.szhg.profile.featureExtract.domain.enums.PersonType;
import cn.szhg.profile.featureExtract.domain.enums.XParamType;
import lombok.Getter;

import java.util.List;

@Getter
public class ExamQueryParams {

    // 动态字段名（来自枚举，安全）
    private String xCodeField;
    private String xNameField;
    private String pCodeField;
    private String pNameField;
    private String pTimeField;
    private String pDeptCodeField;
    private String pDeptNameField;

    // 查询值

    private String timeBegin;
    private String timeEnd;
    private String ieFlag;          // I 或 E，来自 IEPort 枚举

    // 集合条件
    private List<String> district;

    private List<String> depart;

    // -------------------------------
    // 构造方法（推荐使用 Builder）
    // -------------------------------

    private ExamQueryParams() {}

    public static class Builder {
        private final ExamQueryParams params = new ExamQueryParams();

        public Builder xParam(XParamType type) {
            params.xCodeField = type.getCodeField();
            params.xNameField = type.getNameField();
            return this;
        }

        public Builder personType(PersonType type) {
            params.pCodeField = type.getCode();
            params.pNameField = type.getName();
            params.pTimeField = type.getTime();
            params.pDeptCodeField = type.getDeptCode();
            params.pDeptNameField = type.getDeptName();
            return this;
        }


        public Builder timeRange(List<String> time) {
            if (time != null && time.size() >= 2) {
                params.timeBegin = time.get(0).split("T")[0];
                params.timeEnd = time.get(1).split("T")[0];
            }
            return this;
        }

        public Builder iePort(IEPort port) {
            if (port != null) {
                params.ieFlag = port.getCode();
            }
            return this;
        }

        public Builder district(List<String> district) {
            params.district = district;
            return this;
        }

        public Builder depart(List<String> depart) {
            params.depart = depart;
            return this;
        }

        public ExamQueryParams build() {
            return params;
        }
    }

}