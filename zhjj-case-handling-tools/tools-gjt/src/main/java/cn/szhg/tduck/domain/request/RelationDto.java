package cn.szhg.tduck.domain.request;

import lombok.Data;

import java.util.List;

@Data
public class RelationDto {

    List<String> ids;

    String caseId;
}
