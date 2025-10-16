package org.example.clouddemo.controller;

import org.example.clouddemo.feign.ProductFeignClient;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import com.github.xiaoymin.knife4j.annotations.ApiSupport;

import cn.hutool.core.util.IdUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.example.clouddemo.bean.common.entity.Order;
import org.example.clouddemo.bean.common.entity.OrderItem;
import org.example.clouddemo.bean.common.entity.Product;
import org.example.clouddemo.bean.common.param.CreateOrderParam;
import org.example.common.utils.SecurityUtils;
import org.example.common.bean.LoginUser;
import org.example.clouddemo.service.common.OrderItemService;
import org.example.clouddemo.service.common.OrderService;
import org.example.common.exception.AppRunTimeException;
import org.example.common.response.ApiResult;
import org.example.common.response.ApiResultCode;

import lombok.extern.log4j.Log4j2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 订单表 内部接口
 * </p>
 *
 * @author lyt
 * @since 2025-06-15
 */
@RestController("appOrderController")
@RequestMapping("/api/app/order")
@Log4j2
@SuppressWarnings({ "rawtypes", "unchecked" })
@Api(tags = "订单接口")
@ApiSupport(order = 1)
public class OrderController {

    @Autowired
    public OrderService orderService;

    @Autowired
    public OrderItemService orderItemService;

    @Autowired
    public ProductFeignClient productFeignClient;

    @ApiOperation(value = "创建订单", notes = "需要token")
    @ApiOperationSupport(order = 1)
    @PostMapping("createOrder")
    public ApiResult<Order> createOrder(@Validated @RequestBody CreateOrderParam param) {

        // 获取产品信息
        Product find = new Product();
        Map<Long, Integer> productIDs = param.getProductIDs();
        Map<Long, BigDecimal> productPrices = new HashMap<>();
        for (Map.Entry<Long, Integer> entry : productIDs.entrySet()) {
            Long key = entry.getKey();
            find.setId(key);
            ApiResult<Product> productApiResult = productFeignClient.getProductById(find);
            if (!productApiResult.isSuccess()) {
                throw new AppRunTimeException("找不到产品");
            }
            Product product = productApiResult.data;
            productPrices.put(key, product.getPrice());

            log.info("getProductById:{}", product);
        }
        Order order = new Order();
        order.setId(IdUtil.getSnowflake().nextId());

        BigDecimal totalPrice = BigDecimal.ZERO;
        for (Map.Entry<Long, Integer> entry : productIDs.entrySet()) {
            Long key = entry.getKey();
            Integer value = entry.getValue();

            OrderItem orderItem = new OrderItem();
            orderItem.setId(IdUtil.getSnowflake().nextId());
            orderItem.setOrderId(order.getId());
            orderItem.setProductId(key);
            orderItem.setProductCount(value);
            orderItem.setPrice(productPrices.get(key).multiply(new BigDecimal(value)));

            orderItemService.create(orderItem);
            totalPrice = totalPrice.add(orderItem.getPrice());
        }

        Long userId = SecurityUtils.getUserId();
        order.setUserId(userId);
        order.setPrice(totalPrice);
        orderService.create(order);

        order = orderService.selectOne(order);
        log.info("createOrder:{}", order);

        return ApiResult.success(order);
    }

    @ApiOperation(value = "支付订单", notes = "需要token")
    @ApiOperationSupport(order = 2)
    @PostMapping("payOrder/{id}")
    public ApiResult payOrder(@PathVariable("id") String id) {
        if (StringUtils.isEmpty(id)) {
            return ApiResult.res(ApiResultCode.PARAMS_NOT_EXIST);
        }

        Order order = new Order();
        order.setId(Long.valueOf(id));

        // 检查订单是否存在
        order = orderService.selectOne(order);
        if (order == null) {
            return ApiResult.error(ApiResultCode.FAIL);
        }
        // 判断是否有效
        if (!order.getStatus().equals(Integer.valueOf(0))) {
            return ApiResult.error(ApiResultCode.FAIL);
        }

        // 判断是否过期
        LocalDateTime now = LocalDateTime.now();
        if (order.getExpireTime().isBefore(now)) {
            order.setStatus(3);
            orderService.update(order);
            return ApiResult.error(ApiResultCode.FAIL);
        }

        order.setStatus(1);
        orderService.update(order);
        return ApiResult.success();
    }

    @ApiOperation(value = "取消订单", notes = "需要token")
    @ApiOperationSupport(order = 3)
    @PostMapping("cancelOrder/{id}")
    public ApiResult cancelOrder(@PathVariable("id") String id) {
        if (StringUtils.isEmpty(id)) {
            return ApiResult.res(ApiResultCode.PARAMS_NOT_EXIST);
        }

        Order order = new Order();
        order.setId(Long.valueOf(id));

        // 检查订单是否存在
        order = orderService.selectOne(order);
        if (order == null) {
            return ApiResult.error(ApiResultCode.FAIL);
        }
        // 判断是否有效
        if (!order.getStatus().equals(Integer.valueOf(0))) {
            return ApiResult.error(ApiResultCode.FAIL);
        }

        // 判断是否过期
        LocalDateTime now = LocalDateTime.now();
        if (order.getExpireTime().isBefore(now)) {
            order.setStatus(3);
            orderService.update(order);
            return ApiResult.error(ApiResultCode.FAIL);
        }

        order.setStatus(2);
        orderService.update(order);
        return ApiResult.success();
    }

    @PostMapping("list/{page}/{pageSize}")
    public ApiResult list(@PathVariable("page") int page, @PathVariable("pageSize") int pageSize,
            @Validated @RequestBody Order order) {
        Page pageInfo = new Page<>();
        pageInfo.setCurrent(page);
        pageInfo.setSize(pageSize);

        Long userId = SecurityUtils.getUserId();
        order.setUserId(userId);
        IPage result = orderService.selectPageVo(pageInfo, order);

        // 过期时间检查
        List<Order> orders = result.getRecords();
        LocalDateTime now = LocalDateTime.now();
        for (Order o : orders) {
            if (!o.getStatus().equals(Integer.valueOf(0))) {
                continue;
            }
            if (o.getExpireTime().isBefore(now)) {
                o.setStatus(3);
                orderService.update(o);
            }
        }

        return ApiResult.success(result);
    }

    // @PostMapping("queryOne")
    // public ApiResult queryOne(@RequestBody Order order) {
    //     return ApiResult.success(orderService.selectOne(order));
    // }

    // @PostMapping("delete/{id}")
    // public ApiResult delete(@PathVariable("id") String id) {
    //     return ApiResult.success(orderService.delete(id));
    // }

    // @PostMapping("update")
    // public ApiResult update(@RequestBody Order order) {
    //     if (StringUtils.isEmpty(order.getId())) {
    //         return ApiResult.res(ApiResultCode.PARAMS_NOT_EXIST);
    //     }
    //     return ApiResult.success(orderService.update(order));
    // }
}
