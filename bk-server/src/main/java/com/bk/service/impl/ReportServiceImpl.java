package com.bk.service.impl;


import com.bk.entity.Orders;
import com.bk.mapper.ReportMapper;
import com.bk.service.ReportService;
import com.bk.vo.OrderReportVO;
import com.bk.vo.SalesTop10ReportVO;
import com.bk.vo.TurnoverReportVO;
import com.bk.vo.UserReportVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private ReportMapper reportMapper;


    public TurnoverReportVO tunover(LocalDate begin, LocalDate end) {
        List<LocalDate> dateList = new ArrayList<>();
        dateList.add(begin);
        while (!begin.equals(end)) {
            begin = begin.plusDays(1);
            dateList.add(begin);
        }
        List<Double> turnoverList = new ArrayList<>();
        for (LocalDate date : dateList) {
            LocalDateTime beginTime = LocalDateTime.of(date, LocalTime.MIN);
            LocalDateTime endTime = LocalDateTime.of(date, LocalTime.MAX);
            Double turnover = reportMapper.tunover(beginTime, endTime, Orders.COMPLETED);
            turnover = turnover == null ? 0.0 : turnover;
            turnoverList.add(turnover);
        }
        return TurnoverReportVO.builder()
                .dateList(StringUtils.join(dateList, ","))
                .turnoverList(StringUtils.join(turnoverList, ","))
                .build();
    }


    public UserReportVO userReport(LocalDate begin, LocalDate end) {
        List<LocalDate> dateList = new ArrayList<>();
        dateList.add(begin);

        // 填充日期列表
        while (!begin.equals(end)) {
            begin = begin.plusDays(1);
            dateList.add(begin);
        }

        List<Double> newUserList = new ArrayList<>();
        List<Double> totalUserList = new ArrayList<>();

        // 查询每一天的新用户和总用户数
        for (LocalDate date : dateList) {
            LocalDateTime beginTime = LocalDateTime.of(date, LocalTime.MIN);
            LocalDateTime endTime = LocalDateTime.of(date, LocalTime.MAX);

            // 查询新用户数
            Double newUserCount = reportMapper.countNewUsers(beginTime, endTime);
            newUserCount = newUserCount == null ? 0.0 : newUserCount;
            newUserList.add(newUserCount);

            // 查询截至当前日期的总用户数
            Double totalUserCount = reportMapper.countTotalUsers(endTime);
            totalUserCount = totalUserCount == null ? 0.0 : totalUserCount;
            totalUserList.add(totalUserCount);
        }

        return UserReportVO.builder()
                .dateList(StringUtils.join(dateList, ","))
                .newUserList(StringUtils.join(newUserList, ","))
                .totalUserList(StringUtils.join(totalUserList, ","))
                .build();
    }


    public OrderReportVO orderReport(LocalDate begin, LocalDate end) {
        List<LocalDate> dateList = new ArrayList<>();
        dateList.add(begin);

        // 填充日期列表
        while (!begin.equals(end)) {
            begin = begin.plusDays(1);
            dateList.add(begin);
        }

        List<Double> orderCountList = new ArrayList<>();
        List<Double> validOrderCountList = new ArrayList<>();
        int totalOrderCount = 0;  // 总订单数
        int validOrderCount = 0;   // 有效订单数

        for (LocalDate date : dateList) {
            LocalDateTime beginTime = LocalDateTime.of(date, LocalTime.MIN);
            LocalDateTime endTime = LocalDateTime.of(date, LocalTime.MAX);

            // 查询订单数
            Double orderCount = reportMapper.countOrders(beginTime, endTime);
            orderCount = orderCount == null ? 0.0 : orderCount;
            orderCountList.add(orderCount);

            // 查询有效订单数
            Double validOrderCountForDate = reportMapper.countValidOrders(beginTime, endTime, Orders.COMPLETED);
            validOrderCountForDate = validOrderCountForDate == null ? 0.0 : validOrderCountForDate;
            validOrderCountList.add(validOrderCountForDate);

            // 累加总订单数和有效订单数
            totalOrderCount += orderCount.intValue();
            validOrderCount += validOrderCountForDate.intValue();
        }

        // 计算订单完成率
        double orderCompletionRate = totalOrderCount > 0 ? (validOrderCount * 1.0 / totalOrderCount) : 0.0;

        return OrderReportVO.builder()
                .dateList(StringUtils.join(dateList, ","))
                .orderCompletionRate(orderCompletionRate)
                .orderCountList(StringUtils.join(orderCountList, ","))
                .totalOrderCount(totalOrderCount)
                .validOrderCount(validOrderCount)
                .validOrderCountList(StringUtils.join(validOrderCountList, ","))
                .build();
    }


    public SalesTop10ReportVO topten(LocalDate begin, LocalDate end) {
        LocalDateTime beginTime = LocalDateTime.of(begin, LocalTime.MIN);
        LocalDateTime endTime = LocalDateTime.of(end, LocalTime.MAX);

        // 查询销量前十名商品，直接在一个 SQL 查询中完成
        List<Map<String, Object>> topProducts = reportMapper.findTop10ProductsBySalesInRange(beginTime, endTime);

        // 检查是否没有找到任何商品
        if (topProducts.isEmpty()) {
            return SalesTop10ReportVO.builder()
                    .nameList("")
                    .numberList("")
                    .build();
        }

        // 使用 StringBuilder 进行拼接
        StringBuilder nameList = new StringBuilder();
        StringBuilder numberList = new StringBuilder();

        for (Map<String, Object> product : topProducts) {
            // 获取商品名称和总销量
            String name = (String) product.get("name");
            Long totalSales = ((Number) product.get("totalSales")).longValue(); // 确保将其转换为 Long

            // 拼接名称和销量
            if (nameList.length() > 0) {
                nameList.append(",");
                numberList.append(",");
            }
            nameList.append(name);
            numberList.append(totalSales);
        }

        return SalesTop10ReportVO.builder()
                .nameList(nameList.toString())
                .numberList(numberList.toString())
                .build();
    }


}
