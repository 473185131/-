package com.bk.service.impl;

import com.bk.constant.MessageConstant;
import com.bk.constant.StatusConstant;
import com.bk.context.BaseContext;
import com.bk.dto.CategoryDTO;
import com.bk.dto.CategoryPageQueryDTO;
import com.bk.entity.Category;
import com.bk.exception.DeletionNotAllowedException;
import com.bk.mapper.CategoryMapper;
import com.bk.mapper.DishMapper;
import com.bk.mapper.SetMealMapper;
import com.bk.result.PageResult;
import com.bk.service.CategoryService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.security.auth.DestroyFailedException;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Set;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryMapper categoryMapper;
    @Autowired
    private DishMapper dishMapper;
    @Autowired
    private SetMealMapper setMealMapper;
    //添加分类
    public void add(CategoryDTO categoryDTO) {
        Category category = new Category();
        BeanUtils.copyProperties(categoryDTO, category);
        category.setStatus(StatusConstant.ENABLE);
        categoryMapper.add(category);
    }


    public PageResult pageQuery(CategoryPageQueryDTO categoryPageQueryDTO) {
        PageHelper.startPage(categoryPageQueryDTO.getPage(), categoryPageQueryDTO.getPageSize());
        Page<Category> page = categoryMapper.pageQuery(categoryPageQueryDTO);
        long total = page.getTotal();
        List<Category> records = page.getResult();
        return new PageResult(total, records);
    }


    public void changeStatus(Integer status, Long id) {
        Category category = new Category();
        category.setId(id);
        category.setStatus(status);
        categoryMapper.changeStatus(category);
    }


    public void deleteById(Long id) {
        Integer count=dishMapper.countByDishId(id);
        if(count>0){
            throw new DeletionNotAllowedException(MessageConstant.CATEGORY_BE_RELATED_BY_DISH);
        }
        Integer count2=setMealMapper.countByMealId(id);
        if(count2>0){
            throw new DeletionNotAllowedException(MessageConstant.CATEGORY_BE_RELATED_BY_SETMEAL);
        }
        categoryMapper.deleteById(id);
    }


    public List<Category> getByType(String type) {
        List<Category> categoryList = categoryMapper.getByType(type);
        return categoryList;
    }


    public void updateCategory(CategoryDTO categoryDTO) {
        Category category = new Category();
        BeanUtils.copyProperties(categoryDTO, category);
        categoryMapper.updateCategory(category);
    }


    public List<Category> list() {
        List<Category> categoryList= categoryMapper.selectByTypeId();
        return categoryList;
    }


}
