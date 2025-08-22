package cn.szhg.profile.featureExtract.domain.entity;

import cn.szhg.profile.featureExtract.domain.enums.IEPort;
import cn.szhg.profile.featureExtract.domain.enums.PersonType;
import cn.szhg.profile.featureExtract.domain.enums.XParamType;
import lombok.Data;

import java.util.List;

@Data
public class FeatureExtractRequest {
    private String person;

    private String prompt;

    private PersonType person_type;
    private XParamType xParam;
    private String goods_prefix;
    private String agg_time_size;
    private String filter_discrete;
    private List<String> depart;
    private List<String> district;
    private IEPort IE_port;
    private List<String> time;
}
