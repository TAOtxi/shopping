package org.example.clouddemo.service.common.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.clouddemo.bean.common.entity.Order;
import org.example.clouddemo.service.common.mapper.OrderMapper;
import org.example.clouddemo.service.common.OrderService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;


/**
* <p>
* 订单表 服务实现类
* </p>
*
* @author lyt
* @since 2025-06-15
*/
@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order> implements OrderService {

    @Autowired
    private OrderMapper orderMapper;

    @Override
    public IPage<Order> selectPageVo(Page<Order> page, Order order) {
        QueryWrapper<Order> queryWrapper = new QueryWrapper<>(order);
        queryWrapper.orderByDesc("create_time");
        return orderMapper.selectPage(page,queryWrapper);
    }


    @Override
    public Order selectOne(Order order) {
        QueryWrapper<Order> queryWrapper = new QueryWrapper<>(order);
        return orderMapper.selectOne(queryWrapper);
    }

    @Override
    public int create(Order order) {
        return orderMapper.insert(order);
    }

    @Override
    public int update(Order order) {
        return orderMapper.updateById(order);
    }

    @Override
    public int delete(String id) {
        return orderMapper.deleteById(id);
    }
}
