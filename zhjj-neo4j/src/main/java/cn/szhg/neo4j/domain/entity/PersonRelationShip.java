package cn.szhg.neo4j.domain.entity;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author jin
 */
@Data
public class PersonRelationShip implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private Long id;
    private String RelationDesc;
    private Long sourceId;
    private Long targetId;
}
