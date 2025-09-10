package cn.szhg.machine.producer.service;

import cn.szhg.machine.producer.domain.entity.MessageEntity;
import cn.szhg.machine.producer.domain.entity.MqRequestDTO;
import org.springframework.http.HttpStatusCode;

public interface MachineService {


     Boolean promptMessage(MqRequestDTO mqRequestDTO);

     HttpStatusCode sendMessage(MessageEntity messageEntity);

}
