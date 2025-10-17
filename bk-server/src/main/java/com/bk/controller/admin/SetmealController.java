package com.bk.controller.admin;


import com.bk.dto.SetmealDTO;
import com.bk.dto.SetmealPageQueryDTO;
import com.bk.entity.Setmeal;
import com.bk.result.PageResult;
import com.bk.result.Result;
import com.bk.service.SetmealService;
import com.bk.vo.SetmealVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/setmeal")
@Api(tags = "套餐相关接口")
public class SetmealController {
    private static final Logger log = LogManager.getLogger(SetmealController.class);
    @Autowired
    private SetmealService setmealService;

    @PostMapping
    @ApiOperation("新增套餐")
    @CacheEvict(cacheNames = "setmealCache", key = "#setmealDTO.categoryId")
    public Result<String> insertSetmeal(@RequestBody SetmealDTO setmealDTO) {
        log.info("添加套餐，参数为：{}" + setmealDTO);
        setmealService.insertSetmeal(setmealDTO);
        return Result.success();
    }

    @GetMapping("/page")
    @ApiOperation("分页查询套餐")
    public Result<PageResult> pageSetmeal(SetmealPageQueryDTO setmealPageQueryDTO) {
        log.info("分页查询套餐:参数为:{}" + setmealPageQueryDTO);
        PageResult pageResult = setmealService.pageSetmeal(setmealPageQueryDTO);
        return Result.success(pageResult);
    }

    @PostMapping("/status/{status}")
    @CacheEvict(cacheNames = "setmealCache",allEntries = true)
    @ApiOperation("起售停售套餐")
    public Result<String> updateSetmealStatus(@PathVariable("status") Integer status,Long id) {
        log.info("起售停售套餐,参数为:{}，{}", status, id);
        setmealService.changeSetmealStatus(status,id);
        return Result.success();
    }

    @DeleteMapping
    @CacheEvict(cacheNames = "setmealCache",allEntries = true)
    @ApiOperation("删除套餐")
    public Result<String> deleteSetmeal(@RequestParam List<Long> ids) {
        log.info("删除套餐,参数为:{}",ids);
        setmealService.deleteSetmeal(ids);
        return Result.success();
    }

    @GetMapping("/{id}")
    @ApiOperation("根据id查询套餐")
    public Result<SetmealVO> getSetmeal(@PathVariable Long id) {
        log.info("根据id查询菜品:{}",id);
        SetmealVO setmealVO = setmealService.getSetmealById(id);
        return Result.success(setmealVO);
    }

    @PutMapping
    @CacheEvict(cacheNames = "setmealCache",allEntries = true)
    @ApiOperation("修改套餐")
    public Result<String> updateSetmeal(@RequestBody SetmealDTO setmealDTO) {
        log.info("修改套餐：{}"+setmealDTO);
        setmealService.updateSetmeal(setmealDTO);
        return Result.success();
    }
}
