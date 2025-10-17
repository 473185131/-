package com.bk.service;

import com.bk.dto.ShoppingCartDTO;
import com.bk.entity.ShoppingCart;

import java.util.List;

public interface ShoppingCartService {


    List<ShoppingCart> shoppingCartList();

    void deleteShoppingCart();

    void addShoppingCart(ShoppingCartDTO shoppingCartDTO);
}
