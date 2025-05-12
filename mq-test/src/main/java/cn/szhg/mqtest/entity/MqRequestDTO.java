package cn.szhg.mqtest.entity;


import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class MqRequestDTO {
    private String folderName;
    private String folderCreateTime;
    private List<Map<String, Object>> data;
    private String senderIp;

}
