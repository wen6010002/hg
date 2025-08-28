package cn.szhg.videoanalysisweb.yolo.out;//package com.bluefoxyu.output;

import lombok.Data;
import lombok.Getter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 目标检测，分类输出对象
 */
@Data
@ToString
public class DetectionOutput implements Output {

    Double score ;

    String name ;
    Integer batchId ;
    private  Integer clsId;

    private List<Map<String,Integer>> location;

    public DetectionOutput(Integer batchId, Integer x0, Integer y0, Integer x1, Integer y1, Integer clsId, Double score, String name ){

        this.batchId = batchId;

        this.score = score;

        this.name = name;

        this.clsId = clsId;

        this.location = new ArrayList<>();

        Map<String,Integer> xy1 = new HashMap<>();
        Map<String,Integer> xy2 = new HashMap<>();
        Map<String,Integer> xy3 = new HashMap<>();
        Map<String,Integer> xy4 = new HashMap<>();

        xy1.put("x",x0);
        xy1.put("y",y0);

        xy2.put("x",x1);
        xy2.put("y",y0);

        xy3.put("x",x1);
        xy3.put("y",y1);

        xy4.put("x",x0);
        xy4.put("y",y1);

        location.add(xy1);
        location.add(xy2);
        location.add(xy3);
        location.add(xy4);

    }

    @Override
    public Double getConfidence() {
        return score;
    }
}