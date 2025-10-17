package com.bk.service.impl;

import com.bk.constant.MessageConstant;
import com.bk.dto.DishDTO;
import com.bk.dto.DishPageQueryDTO;
import com.bk.entity.Dish;
import com.bk.entity.DishFlavor;
import com.bk.exception.DeletionNotAllowedException;
import com.bk.mapper.DishFlavorMapper;
import com.bk.mapper.DishMapper;
import com.bk.mapper.SetMealMapper;
import com.bk.result.PageResult;
import com.bk.service.DishService;
import com.bk.vo.DishVO;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class DishServiceImpl implements DishService {

    @Autowired
    private DishMapper dishMapper;
    @Autowired
    private SetMealMapper setMealMapper;
    @Autowired
    private DishFlavorMapper dishFlavorMapper;

    public PageResult findByPage(DishPageQueryDTO dishPageQueryDTO) {
        PageHelper.startPage(dishPageQueryDTO.getPage(), dishPageQueryDTO.getPageSize());
        Page<DishVO> page = dishMapper.findByPage(dishPageQueryDTO);
        long total = page.getTotal();
        List<DishVO> record = page.getResult();
        return new PageResult(total, record);
    }

   @Transactional
    public void changeStatus(Integer status, Long id) {
        Dish dish = new Dish();
        dish.setId(id);
        dish.setStatus(status);
        if (status == 1) {
            dishMapper.changeDishStatus(dish);
        } else {
            dishMapper.changeDishStatus(dish);
            List<Long> mealsIdList = setMealMapper.getSetmealsByDishId(id);
//            setMealMapper.updateSetMealStatus(mealsIdList);
        }
    }

    //添加菜品
    @Transactional
    public void saveDish(DishDTO dishDTO) {
        Dish dish = new Dish();
        BeanUtils.copyProperties(dishDTO, dish);
        dishMapper.insertDish(dish);
        Long dishId = dish.getId();
        List<DishFlavor> dishFlavorList = dishDTO.getFlavors();
        if (dishFlavorList != null && dishFlavorList.size() > 0) {
            dishFlavorList.forEach(dishFlavor -> {
                dishFlavor.setDishId(dishId);
            });
        }
        dishFlavorMapper.insertBatch(dishFlavorList);
    }


    @Transactional
    public void deleteDish(List<Long> ids) {
        List<Dish> dishList = dishMapper.getStatusById(ids);
        if (dishList != null && dishList.size() > 0) {
            throw new DeletionNotAllowedException(MessageConstant.DISH_ON_SALE);
        }
        List<Long> setMealIds=setMealMapper.getSetmealsByDishIds(ids);
        if (setMealIds != null && setMealIds.size() > 0) {
            throw new DeletionNotAllowedException(MessageConstant.DISH_BE_RELATED_BY_SETMEAL);
        }
        dishMapper.deleteByIds(ids);
    }

    @Transactional
    public void updateWithFlavor(DishDTO dishDTO) {
        Dish dish = new Dish();
        BeanUtils.copyProperties(dishDTO, dish);
        dishMapper.update(dish);
        dishFlavorMapper.deleteByDishId(dishDTO.getId());
        //重新插入口味数据
        List<DishFlavor> flavors = dishDTO.getFlavors();
        if (flavors != null && flavors.size() > 0) {
            flavors.forEach(dishFlavor -> {
                dishFlavor.setDishId(dishDTO.getId());
            });
            //向口味表插入n条数据
            dishFlavorMapper.insertBatch(flavors);
        }
    }


    public DishVO getByIdWithFlavor(Long id) {
        Dish dish = dishMapper.getById(id);
        List<DishFlavor> dishFlavors = dishFlavorMapper.getByDishId(id);
        DishVO dishVO = new DishVO();
        BeanUtils.copyProperties(dish, dishVO);
        dishVO.setFlavors(dishFlavors);
        return dishVO;
    }


    public List<DishVO> getDishByCategoryId(Long categoryId) {
        List<DishVO> dishVOList=dishMapper.getDishByCategoryId(categoryId);
        return dishVOList;
    }


    public List<DishVO> SelectDish(Dish dish) {
        List<Dish> dishList = dishMapper.SelectDishList(dish);
        List<DishVO> dishVOList = new ArrayList<>();
        for (Dish d : dishList) {
            DishVO dishVO = new DishVO();
            BeanUtils.copyProperties(d,dishVO);
            List<DishFlavor> flavors = dishFlavorMapper.getByDishId(d.getId());
            dishVO.setFlavors(flavors);
            dishVOList.add(dishVO);
        }
        return dishVOList;
    }
}
