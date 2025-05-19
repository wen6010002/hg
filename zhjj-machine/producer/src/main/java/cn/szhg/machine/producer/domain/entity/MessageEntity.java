package cn.szhg.machine.producer.domain.entity;

import lombok.Data;



@Data
public class MessageEntity {
    private String url;
    private String message;
}
