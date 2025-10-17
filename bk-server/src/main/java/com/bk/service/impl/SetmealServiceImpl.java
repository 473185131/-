package com.bk.service.impl;

import com.bk.dto.SetmealDTO;
import com.bk.dto.SetmealPageQueryDTO;
import com.bk.entity.Setmeal;
import com.bk.entity.SetmealDish;
import com.bk.exception.SetmealEnableFailedException;
import com.bk.mapper.DishMapper;
import com.bk.mapper.SetMealMapper;
import com.bk.result.PageResult;
import com.bk.service.SetmealService;
import com.bk.vo.DishItemVO;
import com.bk.vo.SetmealVO;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class SetmealServiceImpl implements SetmealService {

    @Autowired
    private SetMealMapper setMealMapper;
    @Autowired
    private DishMapper dishMapper;

    @Transactional
    public void insertSetmeal(SetmealDTO setmealDTO) {
        Setmeal setmeal = new Setmeal();
        BeanUtils.copyProperties(setmealDTO, setmeal);
        setMealMapper.insertSetmeal(setmeal);
        Long setmealId = setmeal.getId();
        List<SetmealDish> setmealDishList = setmealDTO.getSetmealDishes();
        if (setmealDishList.size() > 0 && setmealDishList != null) {
            setmealDishList.forEach(setmealDish -> {
                setmealDish.setSetmealId(setmealId);
            });
        }
        setMealMapper.insertBatch(setmealDishList);
    }


    public PageResult pageSetmeal(SetmealPageQueryDTO setmealPageQueryDTO) {
        PageHelper.startPage(setmealPageQueryDTO.getPage(), setmealPageQueryDTO.getPageSize());
        Page<SetmealVO> page = setMealMapper.pageSetmeal(setmealPageQueryDTO);
        Long total = page.getTotal();
        List<SetmealVO> setmealVOList = page.getResult();
        return new PageResult(total, setmealVOList);
    }


    public void changeSetmealStatus(Integer status, Long id) {
        Setmeal setmeal = new Setmeal();
        setmeal.setId(id);
        setmeal.setStatus(status);
        if (status == 1) {
            setMealMapper.changeSetmealStatus(setmeal);
        } else {
            List<Integer> statusList = setMealMapper.getDishStatusBy(id);
            for (Integer i : statusList) {
                if (i == 0) {
                    throw new SetmealEnableFailedException("套餐中含有未起售的菜品");
                }
            }
            setMealMapper.changeSetmealStatus(setmeal);
        }
    }


    public void deleteSetmeal(List<Long> ids) {
        setMealMapper.batchDelete(ids);
    }


    public SetmealVO getSetmealById(Long id) {
        SetmealVO setmealVO = new SetmealVO();
        Setmeal setmeal = setMealMapper.getsetmealById(id);
        BeanUtils.copyProperties(setmeal, setmealVO);
        return setmealVO;
    }


    @Transactional
    public void updateSetmeal(SetmealDTO setmealDTO) {
        Setmeal setmeal = new Setmeal();
        BeanUtils.copyProperties(setmealDTO, setmeal);
        setMealMapper.updateSetMeal(setmeal);
        Long setmealId = setmealDTO.getId();
        setMealMapper.deleteSetMealDishById(setmealId);
        List<SetmealDish> setmealDishList = setmealDTO.getSetmealDishes();
        if (setmealDishList.size() > 0 && setmealDishList != null) {
            setmealDishList.forEach(setmealDish -> {
                setmealDish.setSetmealId(setmealId);
            });
            setMealMapper.insertBatch(setmealDishList);
        }
    }


    public List<Setmeal> SelectSetmeallist(Setmeal setmeal) {
        List<Setmeal> list = setMealMapper.list(setmeal);
        return list;
    }


    public List<DishItemVO> getDishItemById(Long id) {
        List<DishItemVO> dishItemVOList = setMealMapper.selectDishById(id);
        return dishItemVOList;
    }


}
