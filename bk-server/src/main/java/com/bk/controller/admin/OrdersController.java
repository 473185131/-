package com.bk.controller.admin;

import com.bk.dto.OrdersCancelDTO;
import com.bk.dto.OrdersPageQueryDTO;
import com.bk.dto.OrdersRejectionDTO;
import com.bk.entity.Orders;
import com.bk.result.PageResult;
import com.bk.result.Result;
import com.bk.service.OrdersService;
import com.bk.vo.OrderStatisticsVO;
import com.bk.vo.OrderVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController("adminOrderController")
@RequestMapping("/admin/order")
@Slf4j
@Api(tags = "管理端订单接口")
public class OrdersController {
    @Autowired
    private OrdersService ordersService;

    @GetMapping("/conditionSearch")
    @ApiOperation("订单搜索")
    public Result<PageResult> conditionSearch(OrdersPageQueryDTO ordersPageQueryDTO) {
        PageResult pageResult = ordersService.conditionSearch(ordersPageQueryDTO);
        return Result.success(pageResult);
    }

    @GetMapping("/statistics")
    @ApiOperation("查看各个类型订单数量")
    public Result<OrderStatisticsVO> statistics() {
        OrderStatisticsVO orderStatisticsVO = ordersService.statistics();
        return Result.success(orderStatisticsVO);
    }

    @GetMapping("/details/{id}")
    @ApiOperation("查询订单详情")
    public Result<OrderVO> details(@PathVariable Long id) {
        OrderVO orderVO = ordersService.details(id);
        return Result.success(orderVO);
    }

    @PutMapping("/confirm")
    @ApiOperation("接单")
    public Result<Integer> confirm(@RequestBody Orders orders) {
        ordersService.confirmOrders(orders);
        return Result.success();
    }

    @PutMapping("/rejection")
    @ApiOperation("拒单")
    public Result<Integer> reject(@RequestBody OrdersRejectionDTO ordersRejectionDTO) {
        ordersService.reject(ordersRejectionDTO);
        return Result.success();
    }

    @PutMapping("/cancel")
    @ApiOperation("取消订单")
    public Result<Integer> cancel(@RequestBody OrdersCancelDTO ordersCancelDTO) {
        ordersService.cancel(ordersCancelDTO);
        return Result.success();
    }

    @PutMapping("/delivery/{id}")
    @ApiOperation("派送订单")
    public Result<Integer> delivery(@PathVariable Long id) {
        ordersService.delivery(id);
        return Result.success();
    }

    @PutMapping("/complete/{id}")
    @ApiOperation("完成订单")
    public Result<Integer> complete(@PathVariable Long id) {
        ordersService.complete(id);
        return Result.success();
    }

}
