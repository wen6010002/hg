package cn.szhg.machine.producer.domain.entity;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class MqRequestDTO {
    @JsonProperty("folder_name")
    private String folderName;
    @JsonProperty("folder_create_time")
    private String folderCreateTime;
    private List<Map<String, Object>> data;
    @JsonProperty("sender_ip")
    private String senderIp;

}
