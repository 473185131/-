package com.bk.service;

import com.bk.dto.SetmealDTO;
import com.bk.dto.SetmealPageQueryDTO;
import com.bk.entity.Setmeal;
import com.bk.result.PageResult;
import com.bk.vo.DishItemVO;
import com.bk.vo.SetmealVO;

import java.util.List;

public interface SetmealService {

    void insertSetmeal(SetmealDTO setmealDTO);

    PageResult pageSetmeal(SetmealPageQueryDTO setmealPageQueryDTO);

    void changeSetmealStatus(Integer status, Long id);

    void deleteSetmeal(List<Long> ids);

    SetmealVO getSetmealById(Long id);

    void updateSetmeal(SetmealDTO setmealDTO);

    List<Setmeal> SelectSetmeallist(Setmeal setmeal);

    List<DishItemVO> getDishItemById(Long id);
}
