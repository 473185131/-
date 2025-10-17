package com.bk.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;

@Mapper
public interface WorkSpaceMapper {
    Integer countNewUsers(LocalDateTime beginTime, LocalDateTime endTime);

    Integer countOrders(LocalDateTime beginTime, LocalDateTime endTime);

    Integer countValidOrders(LocalDateTime beginTime, LocalDateTime endTime, Integer status);

    Double tunover(LocalDateTime beginTime, LocalDateTime endTime, Integer status);

    Integer countAllOrders(LocalDateTime beginTime, LocalDateTime endTime);

    Integer countCancelledOrders(LocalDateTime beginTime, LocalDateTime endTime, Integer status);

    Integer countCompletedOrders(LocalDateTime beginTime, LocalDateTime endTime, Integer status);

    Integer countDeliveredOrders(LocalDateTime beginTime, LocalDateTime endTime, Integer status);

    Integer countWaitingOrders(LocalDateTime beginTime, LocalDateTime endTime, Integer status);

    // 查询停售菜品数量
    @Select("SELECT COUNT(*) FROM dish WHERE status = 0")
    Integer countDiscontinuedDishes();

    // 查询起售菜品数量
    @Select("SELECT COUNT(*) FROM dish WHERE status = 1")
    Integer countSoldDishes();

    // 查询停售套餐数量
    @Select("SELECT COUNT(*) FROM setmeal WHERE status = 0")
    Integer countDiscontinuedSetmeals();

    // 查询起售套餐数量
    @Select("SELECT COUNT(*) FROM setmeal WHERE status = 1")
    Integer countSoldSetmeals();
}
