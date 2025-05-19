package cn.szhg.machine.service;

import java.util.Set;

public interface KeywordsService {

    public Boolean addKeywords(String keywords);

    public Boolean delKeywords(String keywords);


    public Set<String> getKeywords();
}
