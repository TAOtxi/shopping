package org.example.clouddemo.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.example.clouddemo.bean.common.entity.OrderItem;
import org.example.clouddemo.service.common.OrderItemService;

import org.example.common.response.ApiResult;
import org.example.common.response.ApiResultCode;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 订单细项表 内部接口
 * </p>
 *
 * @author lyt
 * @since 2025-06-15
 */
@RestController
@RequestMapping("/api/app/order-item")
public class OrderItemController {

    @Autowired
    public OrderItemService orderItemService;

    @PostMapping("list/{page}/{pageSize}")
    public ApiResult list(@PathVariable("page") int page, @PathVariable("pageSize") int pageSize,
            @RequestBody OrderItem orderItem) {
        Page pageInfo = new Page<>();
        pageInfo.setCurrent(page);
        pageInfo.setSize(pageSize);
        IPage result = orderItemService.selectPageVo(pageInfo, orderItem);
        return ApiResult.success(result);
    }

    // @PostMapping("queryOne")
    // public ApiResult queryOne(@RequestBody OrderItem orderItem) {
    //     return ApiResult.success(orderItemService.selectOne(orderItem));
    // }

    // @PostMapping("delete/{id}")
    // public ApiResult delete(@PathVariable("id") String id) {
    //     return ApiResult.success(orderItemService.delete(id));
    // }

    // @PostMapping("update")
    // public ApiResult update(@RequestBody OrderItem orderItem) {
    //     if (StringUtils.isEmpty(orderItem.getId())) {
    //         return ApiResult.res(ApiResultCode.PARAMS_NOT_EXIST);
    //     }
    //     return ApiResult.success(orderItemService.update(orderItem));
    // }

    // @PostMapping("create")
    // public ApiResult create(@RequestBody OrderItem orderItem) {
    //     return ApiResult.success(orderItemService.create(orderItem));
    // }
}
