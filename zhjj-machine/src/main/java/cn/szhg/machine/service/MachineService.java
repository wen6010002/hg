package cn.szhg.machine.service;

import cn.szhg.machine.entity.MessageEntity;
import cn.szhg.machine.entity.MqRequestDTO;
import org.springframework.http.HttpStatusCode;

public interface MachineService {


    public Boolean promptMessage(MqRequestDTO mqRequestDTO);
    public HttpStatusCode sendMessage(MessageEntity messageEntity);
}
