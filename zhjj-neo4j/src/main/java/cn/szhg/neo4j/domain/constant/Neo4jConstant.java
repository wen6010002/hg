package cn.szhg.neo4j.domain.constant;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

/**
 * neo4j常量类
 * @author jin
 */
@Configuration
public class Neo4jConstant {

    @Value("${neo4j.default.image.code}")
    private String defaultImageCode;

    @Value("${neo4j.default.image.ip}")
    private String defaultImageIp;

    //关系类型
    public static final String RELATION_TYPE_PERSON = "person";
    public static final String RELATION_TYPE_UNIT = "unit";
    
    // 节点类型常量
    public static final String NODE_TYPE_RELATIONSHIP = "RELATIONSHIP";
    
    // 字段名常量
    public static final String COLLEGE_UNIT = "共事单位";
    public static final String FIELD_NAME = "姓名";
    public static final String FIELD_GENDER = "性别";
    public static final String FIELD_CODE = "关号";
    public static final String FIELD_DEPARTMENT = "科室";
    public static final String FIELD_RELATION_DESC = "RelationDesc";
    
    // 默认值常量
    public static final String DEFAULT_VALUE_NOT_FOUND = "未获取";
    public static final String DEFAULT_GENDER = "男性";

    // 静态字段，用于存储值
    public static String DEFAULT_IMAGE_CODE;
    public static String DEFAULT_IMAGE_IP;

    @PostConstruct
    public void init() {
        DEFAULT_IMAGE_CODE = this.defaultImageCode;
        DEFAULT_IMAGE_IP = this.defaultImageIp;
    }

    //协议http
    public static final String PROTOCOL_HTTP = "http://";
    //分隔符“/”
    public static final String SEPARATOR = "/";
    
    // minio文件桶名
    public static final String MINIO_BUCKET_NAME = "images";

    //图片URI
    public static final String IMAGE_URI = "picture/";

    //图片路径后缀
    public static final String IMAGE_PATH_SUFFIX = ".jpg";
    
    // 排除条件常量
    public static final String EXCLUDE_DEPARTMENT_TRAINING = "新入关培训班";
    
    /**
     * 查询特定关员特定关系数量的CQL模板
     * 参数1: 关系类型
     * 参数2: 关号
     * 参数3: 关号(用于排除自身)
     */
    public static final String RELATION_COUNT_QUERY_TEMPLATE =
            "MATCH (p1:`关员`)-[r:%s]->(p2:`关员`) " +
                    "WHERE p1.关号 = '%s' AND p2.关号 <> '%s' " +
                    "RETURN DISTINCT p2";

    /**
     * 查询特定关员特定关系详情的CQL模板
     * 参数1: 关系类型
     * 参数2: 关号
     * 参数3: 关号(用于排除自身)
     */
    public static final String RELATION_QUERY_INFO =
            "MATCH (p1:`关员`)-[r:%s]->(p2:`关员`) " +
                    "WHERE p1.关号 = '%s' AND p2.关号 <> '%s' " +
                    "RETURN p1,r,p2";
    
    /**
     * 查询关员基本信息的CQL模板
     */
    public static final String PERSON_INFO_QUERY = "MATCH (p:`关员`) WHERE p.关号 = '%s' RETURN p";
    
    /**
     * 查询同事单位信息的CQL模板
     */
    public static final String COLLEAGUE_UNIT_QUERY = 
            "MATCH (p1:`关员`)-[r:`关员所在科室`]->(p2:`科室`) " +
            "MATCH (p3:`关员`)-[r2:`关员所在科室`]->(p2:`科室`) " +
            "MATCH (p1:`关员`)-[r3:`同事`]->(p3:`关员`) " +
            "WHERE p1.关号 = '%s' AND NOT p2.`科室` Contains '%s' AND p3.关号 <> '%s' " +
            "RETURN DISTINCT p2";
    
    /**
     * 查询同事信息的CQL模板
     */
    public static final String COLLEAGUE_INFO_QUERY = 
            "MATCH (p1:`关员`)-[r:同事]->(p2:`关员`) " +
            "WHERE p1.关号 = '%s' AND p2.关号 <> '%s' AND r.RelationDesc Contains '%s' " +
            "RETURN p2";
}
