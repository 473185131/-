package com.bk.service;

import com.bk.dto.*;
import com.bk.entity.Orders;
import com.bk.result.PageResult;
import com.bk.vo.OrderPaymentVO;
import com.bk.vo.OrderStatisticsVO;
import com.bk.vo.OrderSubmitVO;
import com.bk.vo.OrderVO;

public interface OrdersService {
    OrderSubmitVO addOrders(OrdersSubmitDTO ordersSubmitDTO);

    OrderPaymentVO payment(OrdersPaymentDTO ordersPaymentDTO);

    PageResult selectHistoryOrders(Integer pageNum, Integer pageSize, Integer status);

    OrderVO details(Long id);

    void cancelOrders(Long id);

    void repetition(Long id);

    PageResult conditionSearch(OrdersPageQueryDTO ordersPageQueryDTO);

    OrderStatisticsVO statistics();

    void confirmOrders(Orders orders);

    void reject(OrdersRejectionDTO ordersRejectionDTO);

    void cancel(OrdersCancelDTO ordersCancelDTO);

    void delivery(Long id);

    void complete(Long id);
}
