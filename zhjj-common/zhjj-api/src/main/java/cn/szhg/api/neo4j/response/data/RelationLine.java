package cn.szhg.api.neo4j.response.data;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author jinwuang
 */
@Data
@AllArgsConstructor

public class RelationLine implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String value;

    private String source;

    private String target;
}
