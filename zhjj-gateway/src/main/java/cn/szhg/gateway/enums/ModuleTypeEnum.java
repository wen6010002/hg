package cn.szhg.gateway.enums;

import lombok.Getter;

@Getter
public enum ModuleTypeEnum {
    PROFILE("profile", "画像服务"),
    ANALYSIS("analysis","大脑服务"),
    OA("oa","OA服务"),
    NEO4J("neo4j","Neo4j服务");

    private final String code;
    private final String name;

    ModuleTypeEnum(String code, String name) {
        this.code = code;
        this.name = name;
    }
}
