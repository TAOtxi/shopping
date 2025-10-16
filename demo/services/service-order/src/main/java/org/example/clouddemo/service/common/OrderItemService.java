package org.example.clouddemo.service.common;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.example.clouddemo.bean.common.entity.OrderItem;
import com.baomidou.mybatisplus.extension.service.IService;
/**
* <p>
* 订单细项表 服务类
* </p>
*
* @author lyt
* @since 2025-06-15
*/

public interface OrderItemService extends IService<OrderItem> {
    IPage selectPageVo(Page<OrderItem> page,OrderItem orderItem);

    OrderItem selectOne(OrderItem orderItem);

    int create(OrderItem orderItem);

    int update(OrderItem orderItem);

    int delete(String id);

}
