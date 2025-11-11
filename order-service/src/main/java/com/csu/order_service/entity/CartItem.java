package com.csu.order_service.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;

@Data
@TableName("cartitem")
public class CartItem {
    @TableField(exist=false)
    private Item item;
    @TableField(value = "username")
    private String username;
    @TableField(value = "itemId")
    private String itemId;
    @TableField(value = "num")
    private int quantity;
    @TableField(value = "delived")
    private int delived;
    @TableField(exist=false)
    private boolean inStock;
    @TableField(exist=false)
    private BigDecimal total;


    public int getDelived() {
        return delived;
    }

    public void setDelived(int delived) {
        this.delived = delived;
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public boolean isInStock() {
        return inStock;
    }

    public void setInStock(boolean inStock) {
        this.inStock = inStock;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }
}

