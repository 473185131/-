package com.bk.controller.admin;

import com.bk.dto.CategoryDTO;
import com.bk.dto.CategoryPageQueryDTO;
import com.bk.entity.Category;
import com.bk.result.PageResult;
import com.bk.result.Result;
import com.bk.service.CategoryService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static jdk.nashorn.internal.runtime.regexp.joni.Config.log;

@RestController
@RequestMapping("/admin/category")
@Api(tags = "分类相关接口")
public class CategoryController {
    private static final Logger log = LoggerFactory.getLogger(CategoryController.class);
    @Autowired
    private CategoryService categoryService;

    // 添加新分类
    @PostMapping
    @ApiOperation(value = "添加新分类", notes = "添加新的分类信息")
    public Result<CategoryDTO> addCategory(@RequestBody CategoryDTO categoryDTO) {
        log.info("添加分类：{}",categoryDTO);
        categoryService.add(categoryDTO);
        return Result.success();
    }

    // 分类分页查询
    @GetMapping("/page")
    @ApiOperation("分类分页查询")
    public Result<PageResult> page(CategoryPageQueryDTO categoryPageQueryDTO) {
        log.info("分类分页查询，参数为：{}", categoryPageQueryDTO);
        PageResult pageResult = categoryService.pageQuery(categoryPageQueryDTO);
        return Result.success(pageResult);
    }

    // 根据ID删除分类
    @DeleteMapping
    @ApiOperation("根据ID删除分类")
    public Result deleteCategory(Long id) {
        log.info("根据ID删除分类，ID：{}", id);
        categoryService.deleteById(id);
        return Result.success();
    }

    // 启用禁用分类
    @PostMapping("/status/{status}")
    @ApiOperation("启用禁用分类")
    public Result saveStatus(@PathVariable Integer status,Long id) {
        log.info("启用禁用分类：{}，ID：{}", status, id);
        categoryService.changeStatus(status, id);
        return Result.success();
    }

    // 根据类型查询分类
    @GetMapping("/list")
    @ApiOperation("根据类型查询分类")
    public Result<List<Category>> getByType(String type) {
        log.info("根据类型查询分类，类型：{}", type);
        List<Category> categories = categoryService.getByType(type);
        return Result.success(categories);
    }

    //修改分类
    @PutMapping
    @ApiOperation("修改分类信息")
    public Result updateCategory(@RequestBody CategoryDTO categoryDTO) {
        log.info("修改分类信息：{}",categoryDTO);
        categoryService.updateCategory(categoryDTO);
        return Result.success();
    }

}
