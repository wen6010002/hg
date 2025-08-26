package cn.szhg.api.neo4j.response.data;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * @author jinwuang
 */
@Data
public class Atlas implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private List<Relation> relations;

    private List<RelationLine> dataLink;

    public Atlas(List<Relation> relations, List<RelationLine> dataLink) {
        this.relations = relations;
        this.dataLink = dataLink;
    }

}
