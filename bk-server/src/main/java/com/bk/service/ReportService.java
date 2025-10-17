package com.bk.service;

import com.bk.vo.OrderReportVO;
import com.bk.vo.SalesTop10ReportVO;
import com.bk.vo.TurnoverReportVO;
import com.bk.vo.UserReportVO;

import java.time.LocalDate;
import java.util.Date;

public interface ReportService {
    TurnoverReportVO tunover(LocalDate begin, LocalDate end);

    UserReportVO userReport(LocalDate begin, LocalDate end);

    OrderReportVO orderReport(LocalDate begin, LocalDate end);

    SalesTop10ReportVO topten(LocalDate begin, LocalDate end);
}
