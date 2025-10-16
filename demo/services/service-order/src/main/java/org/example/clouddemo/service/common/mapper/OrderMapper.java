package org.example.clouddemo.service.common.mapper;

import org.example.clouddemo.bean.common.entity.Order;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
* <p>
* 订单表 Mapper 接口
* </p>
*
* @author lyt
* @since 2025-06-15
*/
@Mapper
public interface OrderMapper extends BaseMapper<Order> {

}
