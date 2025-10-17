package com.bk.mapper;

import com.bk.dto.OrdersCancelDTO;
import com.bk.dto.OrdersPageQueryDTO;
import com.bk.dto.OrdersRejectionDTO;
import com.bk.entity.Orders;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface OrdersMapper {
    void insert(Orders orders);

    Page<Orders> pageQuery(OrdersPageQueryDTO ordersPageQueryDTO);

    @Select("select * from orders where id=#{id}")
    Orders getByid(Long id);

    void update(Orders orders1);

    @Select("select count(*) from orders where status=#{status}")
    Integer countStatus(Integer status);

    @Update("update orders set status=#{status} where id=#{id}")
    void confirmOrders(Long id, Integer status);

    @Update("update orders set status=#{status},rejection_reason=#{rejectionReason} where id=#{id}")
    void rejectOrders(OrdersRejectionDTO ordersRejectionDTO, Integer status);

    @Update("update orders set status=#{status},cancel_reason=#{cancelReason} where id=#{id}")
    void cancelOrders(OrdersCancelDTO ordersCancelDTO, Integer status);

    @Update("update orders set status=#{status} where id=#{id}")
    void delivery(Long id,Integer status);

    @Update("update orders set status=#{status} where id=#{id}")
    void complete(Long id, Integer status);

    @Select("select * from orders where id=#{id} and order_time<#{orderTime}")
    List<Orders> getByStatusAndOrdertimeLT(Integer pendingPayment, LocalDateTime localDateTime);

    @Select("select * from orders where number = #{orderNumber} and user_id= #{userId}")
    Orders getByNumberAndUserId(String orderNumber, Long userId);
}
