package com.bk.mapper;

import com.bk.vo.TurnoverReportVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Mapper
public interface ReportMapper {
    Double tunover(LocalDateTime begin, LocalDateTime end, Integer status);

    Double countNewUsers(LocalDateTime beginTime, LocalDateTime endTime);

    Double countTotalUsers(LocalDateTime endTime);

    Double countOrders(LocalDateTime beginTime, LocalDateTime endTime);

    Double countValidOrders(LocalDateTime beginTime, LocalDateTime endTime,Integer status);

    List<Map<String, Object>> findTop10ProductsBySalesInRange(LocalDateTime beginTime, LocalDateTime endTime);
}
