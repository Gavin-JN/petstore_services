package com.csu.catalog_service.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csu.catalog_service.common.CommonResponse;
import com.csu.catalog_service.entity.Category;
import com.csu.catalog_service.entity.Item;
import com.csu.catalog_service.entity.ItemQuantity;
import com.csu.catalog_service.entity.Product;
import com.csu.catalog_service.persistence.CategoryMapper;
import com.csu.catalog_service.persistence.ItemMapper;
import com.csu.catalog_service.persistence.ItemQuantityMapper;
import com.csu.catalog_service.persistence.ProductMapper;
import com.csu.catalog_service.service.CatalogService;
import com.csu.catalog_service.vo.CategoryVo;
import com.csu.catalog_service.vo.ItemVo;
import com.csu.catalog_service.vo.ProductVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service("catalogService")
public class CatalogServiceImpl implements CatalogService {

    @Autowired
    private CategoryMapper categoryMapper;

    @Autowired
    private ProductMapper productMapper;

    @Autowired
    private ItemMapper itemMapper;

    @Autowired
    private ItemQuantityMapper itemQuantityMapper;


    @Override
    public CommonResponse<Object> getCategory(String categoryId) {
        CategoryVo categoryVo = new CategoryVo();
        Category category = categoryMapper.selectById(categoryId);
        QueryWrapper<Product> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("category", categoryId);
        List<Product> productList = productMapper.selectList(queryWrapper);
        categoryVo.setCategoryId(categoryId);
        categoryVo.setCategoryName(category.getName());
        categoryVo.setProductList(productList);
        return CommonResponse.createForSuccess(categoryVo);
    }

    @Override
    public CommonResponse<Object> getProduct(String productId) {
        ProductVo productVo = new ProductVo();
        Product product = productMapper.selectById(productId);
        QueryWrapper<Item> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("productid", productId);
        List<Item> itemList = itemMapper.selectList(queryWrapper);
        for(Item item : itemList) {
            QueryWrapper<ItemQuantity> queryWrapper2 = new QueryWrapper<>();
            queryWrapper2.eq("itemid",item.getItemId());
            ItemQuantity itemQuantity = new ItemQuantity();
            itemQuantity=itemQuantityMapper.selectOne(queryWrapper2);
            item.setQuantity(itemQuantity.getQuantity());
        }
        productVo.setProductId(productId);
        productVo.setProductName(product.getName());
        productVo.setCategoryId(product.getCategoryId());
        productVo.setItemList(itemList);

        return CommonResponse.createForSuccess(productVo);
    }

    @Override
    public CommonResponse<Object> getItem(String itemId) {

        ItemVo itemVo = new ItemVo();
        Item item = itemMapper.selectById(itemId);
        Product product = productMapper.selectById(item.getProductId());
        ItemQuantity itemQuantity = itemQuantityMapper.selectById(itemId);
        itemVo.setStatus(item.getStatus());
        itemVo.setItemId(itemId);
        itemVo.setProductId(product.getProductId());
        itemVo.setProductName(product.getName());
        itemVo.setDescriptionText(  item.getAttribute1());
        itemVo.setListPrice(item.getListPrice());
        itemVo.setDescriptionImage(product.getDescription());
        itemVo.setQuantity(itemQuantity.getQuantity());

        return CommonResponse.createForSuccess(itemVo);
    }

    @Override
    public CommonResponse<Object> getProductsByKeyword(String keyword) {
        List<Product> productList=new ArrayList<>();
        QueryWrapper<Product> queryWrapper = new QueryWrapper<>();
        queryWrapper.like("name", keyword);
        productList=productMapper.selectList(queryWrapper);
        return CommonResponse.createForSuccess(productList);
    }

    @Override
    public CommonResponse<Object> getProductNameByCategory(String category) {
        QueryWrapper<Product> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("category", category);
        queryWrapper.select(new String[]{"name"});
        List<Product> productList=productMapper.selectList(queryWrapper);
        List<String> petNameList=new ArrayList<>();
        petNameList=productList.stream().map(Product::getName).collect(Collectors.toList());
        return CommonResponse.createForSuccess(petNameList);
    }

    @Override
    public Item getItemByItemId(String itemId) {
        Item item = itemMapper.selectById(itemId);
        QueryWrapper<ItemQuantity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("itemid",itemId);
        ItemQuantity itemQuantity = itemQuantityMapper.selectOne(queryWrapper);
        item.setQuantity(itemQuantity.getQuantity());
        return item;
    }

    @Override
    public List<Product> getProductByCategoryId(String categoryName) {
        List<Product> productList = productMapper.selectList(new QueryWrapper<Product>().eq("category", categoryName));
        return productList;
    }

    @Override
    public Product getProductByProductId(String productId) {
        Product product = productMapper.selectById(productId);
        return product;
    }
}
