package com.bk.service.impl;

import com.bk.entity.Orders;
import com.bk.mapper.WorkSpaceMapper;
import com.bk.service.WorkSpaceService;
import com.bk.vo.BusinessDataVO;
import com.bk.vo.DishOverViewVO;
import com.bk.vo.OrderOverViewVO;
import com.bk.vo.SetmealOverViewVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Service
public class WorkSpaceServiceImpl implements WorkSpaceService {

    @Autowired
    private WorkSpaceMapper workSpaceMapper;

    public BusinessDataVO business(LocalDateTime beginTime, LocalDateTime endTime) {



        // 查询今日新增用户数
        Integer newUsers = workSpaceMapper.countNewUsers(beginTime, endTime);
        newUsers = newUsers == null ? (int) 0.0 : newUsers;

        // 查询今日订单数
        Integer orderCount = workSpaceMapper.countOrders(beginTime, endTime);
        orderCount = orderCount == null ? 0 : orderCount;

        // 查询今日有效订单数（已完成订单）
        Integer validOrderCount = workSpaceMapper.countValidOrders(beginTime, endTime, Orders.COMPLETED);
        validOrderCount = validOrderCount == null ? 0 : validOrderCount;

        // 查询今日营业额
        Double turnover = workSpaceMapper.tunover(beginTime, endTime, Orders.COMPLETED);
        turnover = turnover == null ? 0.0 : turnover;

        // 计算订单完成率
        double orderCompletionRate = orderCount > 0 ? (validOrderCount * 1.0 / orderCount) : 0.0;

        // 计算平均客单价 (营业额 / 有效订单数)
        double unitPrice = validOrderCount > 0 ? turnover / validOrderCount : 0.0;

        // 构建并返回 BusinessDataVO
        return BusinessDataVO.builder()
                .newUsers(newUsers)
                .orderCompletionRate(orderCompletionRate)
                .turnover(turnover)
                .unitPrice(unitPrice)
                .validOrderCount(validOrderCount)
                .build();
    }


    public OrderOverViewVO orderOverview() {
        LocalDateTime beginTime = LocalDateTime.of(LocalDate.now(), LocalTime.MIN);
        LocalDateTime endTime = LocalDateTime.of(LocalDate.now(), LocalTime.MAX);

        // 查询所有订单数量
        Integer allOrders = workSpaceMapper.countAllOrders(beginTime, endTime);

        // 查询已取消订单数量
        Integer cancelledOrders = workSpaceMapper.countCancelledOrders(beginTime, endTime, Orders.CANCELLED);

        // 查询已完成订单数量
        Integer completedOrders = workSpaceMapper.countCompletedOrders(beginTime, endTime, Orders.COMPLETED);

        // 查询待派送订单数量
        Integer deliveredOrders = workSpaceMapper.countDeliveredOrders(beginTime, endTime, Orders.DELIVERY_IN_PROGRESS);

        // 查询待接单订单数量
        Integer waitingOrders = workSpaceMapper.countWaitingOrders(beginTime, endTime, Orders.TO_BE_CONFIRMED);

        // 构建并返回 OrderOverViewVO
        return OrderOverViewVO.builder()
                .allOrders(allOrders)
                .cancelledOrders(cancelledOrders)
                .completedOrders(completedOrders)
                .deliveredOrders(deliveredOrders)
                .waitingOrders(waitingOrders)
                .build();
    }


    public DishOverViewVO overViewDish() {

        // 查询停售菜品数量
        Integer discontinued = workSpaceMapper.countDiscontinuedDishes();

        // 查询起售菜品数量
        Integer sold = workSpaceMapper.countSoldDishes();

        // 返回菜品概览数据
        return DishOverViewVO.builder()
                .discontinued(discontinued)
                .sold(sold)
                .build();
    }


    public SetmealOverViewVO overViewSetmeal() {

        // 查询停售套餐数量
        Integer discontinued = workSpaceMapper.countDiscontinuedSetmeals();

        // 查询起售套餐数量
        Integer sold = workSpaceMapper.countSoldSetmeals();

        // 返回套餐概览数据
        return SetmealOverViewVO.builder()
                .discontinued(discontinued)
                .sold(sold)
                .build();
    }
}
