package org.example.clouddemo.service.common;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.example.clouddemo.bean.common.entity.Order;
import com.baomidou.mybatisplus.extension.service.IService;
/**
* <p>
* 订单表 服务类
* </p>
*
* @author lyt
* @since 2025-06-15
*/

public interface OrderService extends IService<Order> {
    IPage selectPageVo(Page<Order> page,Order order);

    Order selectOne(Order order);

    int create(Order order);

    int update(Order order);

    int delete(String id);
}
