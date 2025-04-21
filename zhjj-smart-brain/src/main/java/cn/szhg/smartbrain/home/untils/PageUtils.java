package cn.szhg.smartbrain.home.untils;


import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.util.ArrayList;
import java.util.Map;


/**
 * PageUtils 自定义分页工具
 *
 * @author WuChaoRun
 * @createTime 2023/5/10 16:14:03
 */
public class PageUtils {
    /**
     * 获取分页参数*
     *
     * @param current 当前页数
     * @param size    每页显示条数
     * @param params  参数
     * @param <T>     分页的类型
     * @return 分页参数
     */
    public static <T> Page<T> getPage(long current, long size, Map<String, Object> params) {
        Page<T> page = new Page<>(current, size);
        if (ObjectUtil.isNull(params)) {
            return page;
        }
        String orderByColumn = MapUtil.getStr(params, "orderByColumn");
        String isAsc = MapUtil.getStr(params, "isAsc");
        if (StrUtil.isBlank(orderByColumn)) {  OrderItem orderItem = new OrderItem();

            return page;
        }
        ArrayList<OrderItem> list = new ArrayList<>();
        OrderItem orderItem = new OrderItem();
        orderItem.setColumn(StrUtil.toUnderlineCase(orderByColumn));
        orderItem.setAsc("ascending".equals(isAsc));
        list.add(orderItem);


        page.setOrders(list);
        return page;
    }

    /**
     * 通过parmas 设置分页的排序参数 *
     *
     * @param page   分页参数
     * @param params 排序参数
     * @param <T>    分页的类型
     */
    public static <T> void setPageOrderByParams(Page<T> page, Map<String, Object> params) {
        if (ObjectUtil.isNull(params)) {
            return;
        }
        String orderByColumn = MapUtil.getStr(params, "orderByColumn");
        String isAsc = MapUtil.getStr(params, "isAsc");
        if (StrUtil.isBlank(orderByColumn)) {
            return;
        }
        ArrayList<OrderItem> list = new ArrayList<>();
        OrderItem orderItem = new OrderItem();
        orderItem.setColumn(StrUtil.toUnderlineCase(orderByColumn));
        orderItem.setAsc("ascending".equals(isAsc));
        page.setOrders(list);
    }
}