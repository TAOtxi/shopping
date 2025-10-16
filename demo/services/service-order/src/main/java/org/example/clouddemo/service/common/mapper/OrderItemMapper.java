package org.example.clouddemo.service.common.mapper;

import org.example.clouddemo.bean.common.entity.OrderItem;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
* <p>
* 订单细项表 Mapper 接口
* </p>
*
* @author lyt
* @since 2025-06-15
*/
@Mapper
public interface OrderItemMapper extends BaseMapper<OrderItem> {

}
