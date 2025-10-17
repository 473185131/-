package com.bk.service;

import com.bk.vo.BusinessDataVO;
import com.bk.vo.DishOverViewVO;
import com.bk.vo.OrderOverViewVO;
import com.bk.vo.SetmealOverViewVO;

import java.time.LocalDateTime;

public interface WorkSpaceService {
    BusinessDataVO business(LocalDateTime beginTime, LocalDateTime endTime);

    OrderOverViewVO orderOverview();

    DishOverViewVO overViewDish();

    SetmealOverViewVO overViewSetmeal();
}
