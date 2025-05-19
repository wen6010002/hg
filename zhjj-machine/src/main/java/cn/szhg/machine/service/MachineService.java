package cn.szhg.machine.service;

import cn.szhg.base.response.PageResponse;

import cn.szhg.machine.domain.entity.HeadManifestExam;
import cn.szhg.machine.domain.entity.HeadManifestExamQuery;
import cn.szhg.machine.domain.entity.MessageEntity;
import cn.szhg.machine.domain.entity.MqRequestDTO;
import org.springframework.http.HttpStatusCode;

public interface MachineService {


    public Boolean promptMessage(MqRequestDTO mqRequestDTO);
    public HttpStatusCode sendMessage(MessageEntity messageEntity);

    PageResponse<HeadManifestExam> page(Integer page, Integer size, HeadManifestExamQuery headManifestExam);
}
