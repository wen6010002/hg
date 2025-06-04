package cn.szhg.domain.service.impl;


import cn.szhg.domain.service.HeadManifestExamService;
import cn.szhg.domain.entity.HeadManifestExam;
import cn.szhg.infrastructure.clickhouse.mapper.HeadManifestExamMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
@DubboService(version = "1.0.0")
public class HeadManifestExamServiceImpl extends ServiceImpl<HeadManifestExamMapper, HeadManifestExam> implements HeadManifestExamService, org.springframework.beans.factory.InitializingBean {



    @Override
    public void afterPropertiesSet() {
        System.out.println("开始执行自动查询...");
        LambdaQueryWrapper<HeadManifestExam> queryWrapper = new LambdaQueryWrapper<>();
        List<HeadManifestExam> list = this.list(queryWrapper);
        System.out.println("查询到的数据条数：" + list.size());
        list.forEach(System.out::println);
        System.out.println("自动查询执行完成");
    }
}
