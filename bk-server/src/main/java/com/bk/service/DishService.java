package com.bk.service;

import com.bk.dto.DishDTO;
import com.bk.dto.DishPageQueryDTO;
import com.bk.entity.Dish;
import com.bk.result.PageResult;
import com.bk.vo.DishVO;

import java.util.List;

public interface DishService {
    PageResult findByPage(DishPageQueryDTO dishPageQueryDTO);

    void changeStatus(Integer status, Long id);

    void saveDish(DishDTO dishDTO);

    void deleteDish(List<Long> ids);

    void updateWithFlavor(DishDTO dishDTO);

    DishVO getByIdWithFlavor(Long id);

    List<DishVO> getDishByCategoryId(Long categoryId);

    List<DishVO> SelectDish(Dish dish);
}
