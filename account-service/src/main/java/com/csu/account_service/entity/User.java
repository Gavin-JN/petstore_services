package com.csu.account_service.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.validation.annotation.Validated;

@Data
@TableName("userinformation")
@Validated
public class User {
    @TableId(value = "username")
    @NotBlank(message = "用户名不能为空")
    private String username;
    @TableField(exist = false)
    private String password;
    @TableField(value = "email")
    @Email(message = "邮箱格式不对")
    private String email;
    @TableField(value = "firstName")
    @NotBlank(message = "情报完整填写姓与名")
    private String firstName;
    @TableField(value = "lastName")
    @NotBlank(message = "情报完整填写姓与名")
    private String lastName;
    @TableField(value = "phone")
    @NotBlank(message = "手机号不能为空")
    private String phone;
    @TableField(value = "sex")
    @NotBlank(message = "性别不能为空")
    private String sex;
    @Digits(integer = 3,fraction = 0,message = "年龄必须为整数")
    @TableField(value = "age")
    private String age;
    @TableField(value = "address")
    @NotBlank(message = "地址不能为空")
    private String address;
    @TableField(value = "country")
    @NotBlank(message = "国家不能为空")
    private String country;
    @TableField(value = "faverCategory")
    @NotBlank(message = "喜欢不能为空")
    private String faverCategory;
    @TableField(value = "cartitemnum")
    private int cartItemNum;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getFaverCategory() {
        return faverCategory;
    }

    public void setFaverCategory(String faverCategory) {
        this.faverCategory = faverCategory;
    }

    public int getCartItemNum() {
        return cartItemNum;
    }

    public void setCartItemNum(int cartItemNum) {
        this.cartItemNum = cartItemNum;
    }
}
