package org.example.clouddemo.service.common.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.clouddemo.bean.common.entity.Product;
import org.example.clouddemo.service.common.mapper.ProductMapper;
import org.example.clouddemo.service.common.ProductService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * <p>
 * 产品表 服务实现类
 * </p>
 *
 * @author lyt
 * @since 2025-06-15
 */
@Service
public class ProductServiceImpl extends ServiceImpl<ProductMapper, Product> implements ProductService {

    @Autowired
    private ProductMapper productMapper;

    @Override
    public IPage<Product> selectPageVo(Page<Product> page, Product product) {
        QueryWrapper<Product> queryWrapper = new QueryWrapper<>(product);
        queryWrapper.orderByDesc("create_time");
        return productMapper.selectPage(page, queryWrapper);
    }

    @Override
    public Product selectOne(Product product) {
        QueryWrapper<Product> queryWrapper = new QueryWrapper<>(product);
        return productMapper.selectOne(queryWrapper);
    }

    @Override
    public int create(Product product) {
        return productMapper.insert(product);
    }

    @Override
    public int update(Product product) {
        return productMapper.updateById(product);
    }

    @Override
    public int delete(String id) {
        return productMapper.deleteById(id);
    }
}
