package cn.szhg.base.entity;

import lombok.Data;

import java.util.List;

@Data
public class MyPage<T> {

    private Long total;

    private Long current;

    private Long pages;

    private Long size;

    private List<T> records;
}
