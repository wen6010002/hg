package cn.szhg.neo4j.domain.entity;

import lombok.Data;

/**
 * 人员实体
 *
 * @author jinwuang
 * @since 2025-08-22
 */
@Data
public class Person {
    
    private Long id;
    private String name;
    private String idCard;
    private String department;
    private String position;
    private String email;
    private String phone;
    private String status;
    private String createdTime;
    private String updatedTime;
}