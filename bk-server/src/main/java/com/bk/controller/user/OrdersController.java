package com.bk.controller.user;

import com.bk.dto.OrdersDTO;
import com.bk.dto.OrdersPageQueryDTO;
import com.bk.dto.OrdersPaymentDTO;
import com.bk.dto.OrdersSubmitDTO;
import com.bk.entity.Orders;
import com.bk.mapper.OrdersMapper;
import com.bk.mapper.ShoppingCartMapper;
import com.bk.mapper.UserMapper;
import com.bk.result.PageResult;
import com.bk.result.Result;
import com.bk.service.OrdersService;
import com.bk.vo.OrderPaymentVO;
import com.bk.vo.OrderStatisticsVO;
import com.bk.vo.OrderSubmitVO;
import com.bk.vo.OrderVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("userOrderController")
@RequestMapping("/user/order")
@Api(tags = "用户端订单接口")
@Slf4j
public class OrdersController {
    @Autowired
    private OrdersService ordersService;


    @PostMapping("/submit")
    @ApiOperation("用户订单接口")
    public Result<OrderSubmitVO> addOrders(@RequestBody OrdersSubmitDTO ordersSubmitDTO) {
        log.info("用户下单，参数为：{}", ordersSubmitDTO);
        OrderSubmitVO orderSubmitVO = ordersService.addOrders(ordersSubmitDTO);
        return Result.success(orderSubmitVO);
    }

    @PutMapping("/payment")
    @ApiOperation("订单支付")
    public Result<OrderPaymentVO> payment(@RequestBody OrdersPaymentDTO ordersPaymentDTO) throws Exception {
        log.info("订单支付：{}", ordersPaymentDTO);
        OrderPaymentVO orderPaymentVO = ordersService.payment(ordersPaymentDTO);
        orderPaymentVO.setNonceStr("1");
        orderPaymentVO.setPackageStr("1");
        orderPaymentVO.setPaySign("1");
        orderPaymentVO.setSignType("1");
        orderPaymentVO.setTimeStamp("1");
        log.info("生成预支付交易单：{}", orderPaymentVO);
        return Result.success(orderPaymentVO);
    }

    @GetMapping("/historyOrders")
    @ApiOperation("查询订单")
    public Result<PageResult> getOrders(Integer page, Integer pageSize, Integer status) throws Exception {
        PageResult pageResult = ordersService.selectHistoryOrders(page, pageSize, status);
        return Result.success(pageResult);
    }

    @GetMapping("/orderDetail/{id}")
    @ApiOperation("查询订单详情")
    public Result<OrderVO> deatls(@PathVariable("id") Long id) throws Exception {
        OrderVO orderVO = ordersService.details(id);
        return Result.success(orderVO);
    }

    @PutMapping("/cancel/{id}")
    @ApiOperation("取消订单")
    public Result cancel(@PathVariable("id") Long id) throws Exception {
        ordersService.cancelOrders(id);
        return Result.success();
    }

    @PostMapping("/repetition/{id}")
    @ApiOperation("再来一单")
    public Result repetition(@PathVariable("id") Long id) throws Exception {
        ordersService.repetition(id);
        return Result.success();
    }


}
