package org.example.clouddemo.service.common.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.clouddemo.bean.common.entity.OrderItem;
import org.example.clouddemo.service.common.mapper.OrderItemMapper;
import org.example.clouddemo.service.common.OrderItemService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
* <p>
* 订单细项表 服务实现类
* </p>
*
* @author lyt
* @since 2025-06-15
*/
@Service
public class OrderItemServiceImpl extends ServiceImpl<OrderItemMapper, OrderItem> implements OrderItemService {

    @Autowired
    private OrderItemMapper orderItemMapper;

    @Override
    public IPage<OrderItem> selectPageVo(Page<OrderItem> page, OrderItem orderItem) {
        QueryWrapper<OrderItem> queryWrapper = new QueryWrapper<>(orderItem);
        return orderItemMapper.selectPage(page,queryWrapper);
    }


    @Override
    public OrderItem selectOne(OrderItem orderItem) {
        QueryWrapper<OrderItem> queryWrapper = new QueryWrapper<>(orderItem);
        return orderItemMapper.selectOne(queryWrapper);
    }

    @Override
    public int create(OrderItem orderItem) {
        return orderItemMapper.insert(orderItem);
    }

    @Override
    public int update(OrderItem orderItem) {
        return orderItemMapper.updateById(orderItem);
    }

    @Override
    public int delete(String id) {
        return orderItemMapper.deleteById(id);
    }
}
