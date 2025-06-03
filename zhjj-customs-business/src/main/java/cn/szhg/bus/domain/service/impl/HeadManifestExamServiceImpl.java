package cn.szhg.bus.domain.service.impl;

import cn.szhg.bus.domain.entity.HeadManifestExam;
import cn.szhg.bus.domain.mapper.HeadManifestExamMapper;
import cn.szhg.bus.domain.service.HeadManifestExamService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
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
