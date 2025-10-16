package org.example.clouddemo.controller.admin;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.example.clouddemo.bean.common.entity.User;
import org.example.clouddemo.service.common.UserService;
import org.example.common.response.ApiResult;
import org.example.common.response.ApiResultCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;


/**
 * <p>
 * 用户表 内部接口
 * </p>
 * 对于管理后台的接口
 *
 * @author hzg
 * @since 2025-06-06
 */

@RestController
@RequestMapping("/api/admin/user")
public class UserController {

    @Autowired
    public UserService userService;

    @PostMapping("list/{page}/{pageSize}")
    public ApiResult list(@PathVariable("page") int page, @PathVariable("pageSize") int pageSize, @RequestBody User user) {
        Page pageInfo = new Page<>();
        pageInfo.setCurrent(page);
        pageInfo.setSize(pageSize);
        IPage result = userService.selectPageVo(pageInfo, user);
        return ApiResult.success(result);
    }

    @PostMapping("queryOne")
    public ApiResult queryOne(@RequestBody User user) {
        return ApiResult.success(userService.selectOne(user));  
    }


    @PostMapping("delete/{id}")
    public ApiResult delete(@PathVariable("id") String id) {
        return ApiResult.success(userService.delete(id));
    }

    @PostMapping("update")
    public ApiResult update(@RequestBody User user) {
        if (StringUtils.isEmpty(user.getId())) {
            return ApiResult.res(ApiResultCode.PARAMS_NOT_EXIST);
        }
        return ApiResult.success(userService.update(user));
    }

}
