package cn.szhg.machine.producer.service.impl;

import cn.szhg.machine.producer.constant.MachineConstant;
import cn.szhg.machine.producer.service.KeywordsService;
import cn.szhg.stream.producer.StreamProducer;
import lombok.RequiredArgsConstructor;
import org.redisson.api.RSet;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class KeywordsServiceImpl implements KeywordsService {

    private final RestTemplate restTemplate;

    private final StreamProducer streamProducer;

    @Autowired
    private RedissonClient redissonClient;


    @Override
    public Boolean addKeywords(String keywords) {
        // 在redis的 set中添加值
        RSet<String> redisSet = redissonClient.getSet(MachineConstant.MACHINE_KEY);
        return redisSet.add(keywords);
    }

    @Override
    public Boolean delKeywords(String keywords) {
        RSet<String> redisSet = redissonClient.getSet(MachineConstant.MACHINE_KEY);
        return redisSet.remove(keywords);
    }

    @Override
    public Set<String> getKeywords() {
        RSet<String> redisSet = redissonClient.getSet(MachineConstant.MACHINE_KEY);
        return redisSet;
    }
}
