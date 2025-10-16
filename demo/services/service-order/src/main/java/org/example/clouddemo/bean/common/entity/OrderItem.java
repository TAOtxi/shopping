package  org.example.clouddemo.bean.common.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
* <p>
* 订单细项表
* </p>
*
* @author lyt
* @since 2025-06-15
*/
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_order_item")
@ApiModel(value="OrderItem对象", description="订单细项表")
public class OrderItem implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "订单细项ID")
    @TableId("id")
    private Long id;

    @ApiModelProperty(value = "订单ID")
    @TableField("order_id")
    private Long orderId;

    @ApiModelProperty(value = "产品ID")
    @TableField("product_id")
    private Long productId;

    @ApiModelProperty(value = "产品数量")
    @TableField("product_count")
    private Integer productCount;

    @ApiModelProperty(value = "总价格")
    @TableField("price")
    private BigDecimal price;
}
