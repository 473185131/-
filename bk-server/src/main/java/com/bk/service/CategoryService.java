package com.bk.service;

import com.bk.dto.CategoryDTO;
import com.bk.dto.CategoryPageQueryDTO;
import com.bk.entity.Category;
import com.bk.result.PageResult;

import java.util.List;

public interface CategoryService {
    void add(CategoryDTO categoryDTO);

    PageResult pageQuery(CategoryPageQueryDTO categoryPageQueryDTO);

    void changeStatus(Integer status, Long id);

    void deleteById(Long id);

    List<Category> getByType(String type);

    void updateCategory(CategoryDTO categoryDTO);

    List<Category> list();
}
