package cn.szhg.tduck.common.entity;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.Data;

/**
 * @author : smalljop
 * @description : 分页
 * @create : 2020-12-09 10:47
 **/
@Data
public class PageRequest {

    private int current = 1;
    private int size = 20;


    public int getOffsetNum() {
        return (current - 1) * size;
    }

    public Page toMybatisPage() {
        return new Page(current, size);
    }
}
