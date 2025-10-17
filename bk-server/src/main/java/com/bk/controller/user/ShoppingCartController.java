package com.bk.controller.user;

import com.bk.dto.ShoppingCartDTO;
import com.bk.entity.DishFlavor;
import com.bk.entity.ShoppingCart;
import com.bk.result.Result;
import com.bk.service.ShoppingCartService;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user/shoppingCart")
@Api(tags = "购物车相关接口")
@Slf4j
public class ShoppingCartController {
    @Autowired
    private ShoppingCartService shoppingCartService;

    @PostMapping
    @RequestMapping("/add")
    public Result<Integer> add(@RequestBody ShoppingCartDTO shoppingCartDTO) {
        log.info("添加购物车，参数为：{}", shoppingCartDTO);
        shoppingCartService.addShoppingCart(shoppingCartDTO);
        return Result.success();
    }

    @GetMapping
    @RequestMapping("/list")
    public Result<List<ShoppingCart>> list() {
        List<ShoppingCart> shoppingCartList = shoppingCartService.shoppingCartList();
        return Result.success(shoppingCartList);
    }

    @DeleteMapping
    @RequestMapping("/clean")
    public Result<Integer> clean() {
        shoppingCartService.deleteShoppingCart();
        return Result.success();
    }
}
