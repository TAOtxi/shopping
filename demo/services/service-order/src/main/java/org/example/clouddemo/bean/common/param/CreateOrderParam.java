package org.example.clouddemo.bean.common.param;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Map;

import javax.validation.constraints.NotEmpty;

@ApiModel("创建产品参数")
@Data
public class CreateOrderParam {

    @ApiModelProperty(value = "产品ID列表", required = true)
    @NotEmpty(message = "不能为空")
    private Map<Long, Integer> productIDs;
}
