package com.bk.task;

import com.bk.entity.Orders;
import com.bk.mapper.OrdersMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Component
@Slf4j
public class OrderTask {

    @Autowired
    private OrdersMapper ordersMapper;

//    @Scheduled(cron = "0 * * * * ?")
//    public void processTimeoutOrder(){
//        LocalDateTime localDateTime = LocalDateTime.now().minusMinutes(60);
//        List<Orders> ordersList = ordersMapper.getByStatusAndOrdertimeLT(Orders.PENDING_PAYMENT, localDateTime);
//        if(ordersList != null && ordersList.size() > 0){
//            ordersList.forEach(order -> {
//                order.setStatus(Orders.CANCELLED);
//                order.setCancelReason("支付超时，自动取消");
//                order.setCancelTime(LocalDateTime.now());
//                ordersMapper.update(order);
//            });
//        }
//        log.info("处理支付超时订单：{}", new Date());
//    }
    /**
     * 处理“派送中”状态的订单
     */
    @Scheduled(cron = "0 0 2 * * ?")
    public void processDeliveryOrder(){
        log.info("处理派送中订单：{}", new Date());
        LocalDateTime time = LocalDateTime.now().minusHours(2);
        List<Orders> ordersList = ordersMapper.getByStatusAndOrdertimeLT(Orders.DELIVERY_IN_PROGRESS, time);
        if(ordersList != null && ordersList.size() > 0){
            ordersList.forEach(order -> {
                order.setStatus(Orders.COMPLETED);
                ordersMapper.update(order);
            });
        }
    }
}
