package com.bk.controller.admin;

import com.bk.result.Result;
import com.bk.service.WorkSpaceService;
import com.bk.vo.BusinessDataVO;
import com.bk.vo.DishOverViewVO;
import com.bk.vo.OrderOverViewVO;
import com.bk.vo.SetmealOverViewVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@RestController
@RequestMapping("/admin/workspace")
@Api(tags = "工作台相关接口")
public class WorkSpaceController {

    @Autowired
    private WorkSpaceService workSpaceService;


    @GetMapping("/businessData")
    @ApiOperation("今日数据")
    public Result<BusinessDataVO> businessData() {
        LocalDateTime beginTime = LocalDateTime.of(LocalDate.now(), LocalTime.MIN);
        LocalDateTime endTime = LocalDateTime.of(LocalDate.now(), LocalTime.MAX);
        BusinessDataVO businessDataVO = workSpaceService.business(beginTime,endTime);
        return Result.success(businessDataVO);
    }

    @GetMapping("/overviewOrders")
    @ApiOperation("订单管理")
    public Result<OrderOverViewVO> overviewOrders() {
        OrderOverViewVO orderOverViewVO = workSpaceService.orderOverview();
        return Result.success(orderOverViewVO);
    }

    @GetMapping("/overviewDishes")
    @ApiOperation("菜品总览")
    public Result<DishOverViewVO> overViewDish() {
        DishOverViewVO dishOverViewVO = workSpaceService.overViewDish();
        return Result.success(dishOverViewVO);
    }

    @GetMapping("/overviewSetmeals")
    @ApiOperation("套餐总览")
    public Result<SetmealOverViewVO> overViewSetmeal() {
        SetmealOverViewVO setmealOverViewVO = workSpaceService.overViewSetmeal();
        return Result.success(setmealOverViewVO);
    }


}
