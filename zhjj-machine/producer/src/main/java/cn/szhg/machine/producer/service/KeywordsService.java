package cn.szhg.machine.producer.service;

import java.util.Set;

public interface KeywordsService {

    Boolean addKeywords(String keywords);

    Boolean delKeywords(String keywords);


    Set<String> getKeywords();
}
