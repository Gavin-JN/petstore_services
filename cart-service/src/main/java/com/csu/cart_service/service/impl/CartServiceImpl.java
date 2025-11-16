package com.csu.cart_service.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csu.cart_service.common.CommonResponse;
import com.csu.cart_service.entity.*;
import com.csu.cart_service.persistence.*;
import com.csu.cart_service.service.CartService;
import com.csu.cart_service.service.CatalogServiceClient;
import com.csu.cart_service.vo.CartVo;
import com.csu.cart_service.vo.OrderVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service("cartService")
public class CartServiceImpl implements CartService {

    @Autowired
    private CartMapper cartMapper;

    @Autowired
    private ItemMapper itemMapper;

    @Autowired
    private CategoryMapper categoryMapper;

    @Autowired
    private ItemQuantityMapper itemQuantityMapper;

    @Autowired
    private CatalogServiceClient catalogServiceClient;

    @Autowired
    private UserMapper userMapper;


    @Override
    public CommonResponse<Object> getCartByUsername(String username) {

        CartVo cartVo = new CartVo();
        List<CartItem> items = new ArrayList<CartItem>();
        QueryWrapper<CartItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", username);
        Cart cart = new Cart();
        cart.setItemList(
                cartMapper.selectList(queryWrapper)
        );
        cartVo.setUsername(username);
        cartVo.setCart(cart);
        List<Item> items2=new ArrayList<>();
        List<CartItem> itemList=cartVo.getCart().getItemList();
        double total=0;
        for(int i=0;i<cartVo.getCart().getItemList().size();i++){
            Item item= (Item) catalogServiceClient.getItem( itemList.get(i).getItemId()).getData();
            itemList.get(i).setItem(item);
            itemList.get(i).setInStock(item.getStatus().equals("1"));
            itemList.get(i).setTotal(BigDecimal.valueOf((item.getListPrice().doubleValue()*itemList.get(i).getQuantity())));
            itemList.get(i).getItem().setProduct((Product) catalogServiceClient.getCategoryProducts(itemList.get(i).getItem().getProductId()).getData());
            items2.add(item);
            total+=itemList.get(i).getQuantity() * item.getListPrice().doubleValue();
        }
        cartVo.setTotal(total);
        cartVo.setItems(items2);
        return CommonResponse.createForSuccess(cartVo);
    }

    @Override
    public CommonResponse<Object> clearCart(String username) {
        QueryWrapper<CartItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", username);
        int isClear=cartMapper.delete(queryWrapper);
        if(isClear>0){
            User user=userMapper.selectOne(new QueryWrapper<User>().eq("username", username));
            user.setCartItemNum(0);
            userMapper.update(user,new QueryWrapper<User>().eq("username", username));
            return CommonResponse.createForSuccessMessage("success");
        }else {
            return CommonResponse.createForError("error in clearCart");
        }
    }


    @Override
    public CommonResponse<Object> getFaverList(String username) {
        User user = userMapper.selectOne(new QueryWrapper<User>().eq("username", username));
        List<Product> productList=new ArrayList<>();
        productList=(List<Product>)catalogServiceClient.getCategory(user.getFaverCategory()).getData();

        return CommonResponse.createForSuccess(productList);
    }

    @Override
    public CommonResponse<Object> addItem(String username, String itemId) {
        int num=1;
        int right;
        CartItem cartItem=new CartItem();
        cartItem.setItemId(itemId);
        cartItem.setUsername(username);
        QueryWrapper<CartItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", username);
        queryWrapper.eq("itemId", itemId);
        List<CartItem> cartItemList=cartMapper.selectList(queryWrapper);
        if(!cartItemList.isEmpty()){
            cartItem.setQuantity(cartItemList.get(0).getQuantity()+num);
            right=cartMapper.update(cartItem,queryWrapper);
        }
        else {
            cartItem.setQuantity(num);
            right=cartMapper.insert(cartItem);
        }
        QueryWrapper<ItemQuantity> qw=new QueryWrapper<>();
        qw.eq("itemid",itemId);
        ItemQuantity itemQuantity=itemQuantityMapper.selectOne(qw);
        itemQuantity.setQuantity(itemQuantity.getQuantity()-num);
        itemQuantityMapper.update(itemQuantity,qw);
        if(right>0){
            User user=userMapper.selectOne(new QueryWrapper<User>().eq("username", username));
            user.setCartItemNum(user.getCartItemNum()+num);
            userMapper.update(user,new QueryWrapper<User>().eq("username", username));
            return CommonResponse.createForSuccessMessage("success");
        }
        else{
            return CommonResponse.createForError("error  in addItem");
        }
    }

    @Override
    public CommonResponse<Object> removeItem(String username, String itemId) {
        // 创建一个QueryWrapper对象，用于查询CartItem表
        QueryWrapper<CartItem> queryWrapper = new QueryWrapper<>();
        // 设置查询条件，username和itemId相等
        queryWrapper.eq("username", username);
        queryWrapper.eq("itemId", itemId);
        // 根据查询条件查询CartItem表，返回一个CartItem对象
        CartItem cartItem=cartMapper.selectOne(queryWrapper);
        // 获取CartItem对象的quantity属性
        int num=cartItem.getQuantity();
        // 创建一个QueryWrapper对象，用于查询ItemQuantity表
        QueryWrapper<ItemQuantity> qw=new QueryWrapper<>();
        // 设置查询条件，itemid相等
        qw.eq("itemid",itemId);
        // 根据查询条件查询ItemQuantity表，返回一个ItemQuantity对象
        ItemQuantity itemQuantity=itemQuantityMapper.selectOne(qw);
        // 将ItemQuantity对象的quantity属性加num
        itemQuantity.setQuantity(itemQuantity.getQuantity()+num);
        // 更新ItemQuantity表
        itemQuantityMapper.update(itemQuantity,qw);
        // 根据查询条件删除CartItem表中的数据
        int isRemove=cartMapper.delete(queryWrapper);
        // 如果删除成功
        if(isRemove>0){
            // 创建一个QueryWrapper对象，用于查询User表
            User user=userMapper.selectOne(new QueryWrapper<User>().eq("username", username));
            // 将User对象的cartItemNum属性减num
            user.setCartItemNum(user.getCartItemNum()-num);
            userMapper.update(user,new QueryWrapper<User>().eq("username", username));
            BigDecimal alltotal=BigDecimal.ZERO;
            QueryWrapper<CartItem> qw1=new QueryWrapper<>();
            qw1.eq("username", username);
            List<CartItem> cartItemList=cartMapper.selectList(qw1);
            for(int i=0;i<cartItemList.size();i++){
                CartItem cartItem1=cartItemList.get(i);
                QueryWrapper<Item> qw2=new QueryWrapper<>();
                qw2.eq("itemid", cartItem1.getItemId());
                Item item1=itemMapper.selectOne(qw2);
                alltotal = alltotal.add(item1.getListPrice().multiply(BigDecimal.valueOf(cartItem1.getQuantity())));
            }


            // 返回一个成功的信息
            return CommonResponse.createForSuccess(alltotal);
        }
        // 如果删除失败，返回一个错误的信息
        return CommonResponse.createForError("error  in removeItem");
    }


    //返回的是更新后购物车的总价
    @Override
    public CommonResponse<Object> updateCartItem(String username, String itemId, String quantity) {

        QueryWrapper<CartItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", username);
        queryWrapper.eq("itemId", itemId);
        CartItem cartItem=cartMapper.selectOne(queryWrapper);

        //更新数据库购物车的信息
        int usedNum=cartItem.getQuantity();
        cartItem.setQuantity(Integer.parseInt(quantity));
        int s=Integer.parseInt(quantity)-usedNum;
        cartMapper.update(cartItem,queryWrapper);

        //更新库存信息
        QueryWrapper<ItemQuantity> qw=new QueryWrapper<>();
        qw.eq("itemid",itemId);
        ItemQuantity itemQuantity=itemQuantityMapper.selectOne(qw);
        itemQuantity.setQuantity(itemQuantity.getQuantity()+s);
        itemQuantityMapper.update(itemQuantity,qw);

        //更新用户数据库内的购物车商品数量
        QueryWrapper<User> userQueryWrapper=new QueryWrapper<>();
        userQueryWrapper.eq("username", username);
        User user=userMapper.selectOne(userQueryWrapper);
        user.setCartItemNum(user.getCartItemNum()+s);
        userMapper.update(user,userQueryWrapper);

        BigDecimal alltotal=BigDecimal.ZERO;
        QueryWrapper<CartItem> qw1=new QueryWrapper<>();
        qw1.eq("username", username);
        List<CartItem> cartItemList=cartMapper.selectList(qw1);
        for(int i=0;i<cartItemList.size();i++){
            CartItem cartItem1=cartItemList.get(i);
            QueryWrapper<Item> qw2=new QueryWrapper<>();
            qw2.eq("itemid", cartItem1.getItemId());
            Item item1=itemMapper.selectOne(qw2);
            alltotal = alltotal.add(item1.getListPrice().multiply(BigDecimal.valueOf(cartItem1.getQuantity())));
        }

        return CommonResponse.createForSuccess(alltotal);
    }

    @Override
    public CommonResponse<Object> getOrder(String username) {
        User user=userMapper.selectOne(new QueryWrapper<User>().eq("username", username));
        CartVo cartVo = new CartVo();
        List<CartItem> items = new ArrayList<CartItem>();
        QueryWrapper<CartItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", username);
        Cart cart = new Cart();
        cart.setItemList(
                cartMapper.selectList(queryWrapper)
        );
        cartVo.setUsername(username);
        cartVo.setCart(cart);
        List<Item> items2=new ArrayList<>();
        List<CartItem> itemList=cartVo.getCart().getItemList();
        double total=0;
        for(int i=0;i<cartVo.getCart().getItemList().size();i++){
            Item item= (Item) catalogServiceClient.getItem( itemList.get(i).getItemId()).getData();
            itemList.get(i).setItem(item);
            itemList.get(i).setInStock(item.getStatus().equals("1"));
            itemList.get(i).setTotal(BigDecimal.valueOf((item.getListPrice().doubleValue()*itemList.get(i).getQuantity())));
            itemList.get(i).getItem().setProduct((Product) catalogServiceClient.getCategoryProducts(itemList.get(i).getItem().getProductId()).getData());
            items2.add(item);
            total+=itemList.get(i).getQuantity() * item.getListPrice().doubleValue();
        }
        cartVo.setTotal(total);
        cartVo.setItems(items2);
        OrderVo orderVo=new OrderVo();
        orderVo.setCart(cartVo);
        orderVo.setUser(user);
        return CommonResponse.createForSuccess(orderVo);
    }
}
