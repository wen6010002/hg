package cn.szhg.test.service.impl;

import cn.szhg.test.infrastructure.clickhouse.mapper.Terchermapper;
import cn.szhg.test.eneity.Tercher;


import cn.szhg.test.service.SaveTercherService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SaveTercherServiceImpl extends ServiceImpl<Terchermapper, Tercher> implements SaveTercherService {
    @Autowired
    private Terchermapper terchermapper;

    @PostConstruct
    @Override
    public void testSelect() {
        Tercher teacher1 = terchermapper.selectById("1");
        if (teacher1 != null) {
            System.out.println("Found teacher: " + teacher1.getName());
        } else {
            System.out.println("No teacher found with ID 1.");
        }
        int page=1;
        int size=10;
        Page<Tercher> page1 =this.page(new Page<Tercher>(page, size), new QueryWrapper<Tercher>());
        System.out.println("Total records: " + page1.getTotal());

        // 打印当前页的数据
        page1.getRecords().forEach(teacher ->
                        System.out.println("Teacher: " + teacher.getName() + ", ID: " + teacher.getId()+",course: "+teacher.getTeacherCourse())
                // 假设Teacher实体中有getName和getId方法，请根据实际情况调整
        );
    }
}
