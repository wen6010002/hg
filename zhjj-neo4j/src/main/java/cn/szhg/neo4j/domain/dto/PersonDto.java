package cn.szhg.neo4j.domain.dto;

import lombok.Data;

/**
 * 人员DTO
 *
 * @author jinwuang
 * @since 2025-08-22
 */
@Data
public class PersonDto {
    
    private String name;
    private String idCard;
    private String department;
    private String position;
    private String email;
    private String phone;
}