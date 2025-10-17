package com.bk.controller.admin;

import com.bk.dto.DishDTO;
import com.bk.dto.DishPageQueryDTO;
import com.bk.entity.Dish;
import com.bk.result.PageResult;
import com.bk.result.Result;
import com.bk.service.DishService;
import com.bk.vo.DishVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/admin/dish")
@Api(tags = "菜品相关接口")
public class DishController {
    private static final Logger log = LoggerFactory.getLogger(DishController.class);
    @Autowired
    private DishService dishService;

    @Autowired
    private RedisTemplate redisTemplate;

    @GetMapping("/page")
    @ApiOperation("菜品分页查询")
    public Result<PageResult> getDish(DishPageQueryDTO dishPageQueryDTO) {
        log.info("菜品分页查询,参数为:{}", dishPageQueryDTO);
        PageResult pageResult = dishService.findByPage(dishPageQueryDTO);
        return Result.success(pageResult);
    }

    @PostMapping("/status/{status}")
    @ApiOperation("启用禁用分类")
    public Result<Dish> updateStatus(@PathVariable Integer status, Long id) {
        log.info("启用禁用分类，参数为:{},{}", status, id);
        cleanCache("dish_*");
        dishService.changeStatus(status, id);
        return Result.success();
    }

    @PostMapping
    @ApiOperation("新增菜品")
    public Result saveDish(@RequestBody DishDTO dishDTO) {
        log.info("新增菜品，参数为：{}", dishDTO);
        String key = "dish_*";
        cleanCache(key);
        dishService.saveDish(dishDTO);
        return Result.success();
    }

    @DeleteMapping
    @ApiOperation("删除菜品")
    public Result deleteDish(@RequestParam List<Long> ids) {
        log.info("删除菜品，参数为：{}", ids);
        cleanCache("dish_" + ids);
        dishService.deleteDish(ids);
        return Result.success();
    }

    @GetMapping("/{id}")
    @ApiOperation("根据id查询菜品")
    public Result<DishVO> getById(@PathVariable Long id) {
        log.info("根据id查询菜品：{}", id);
        DishVO dishVO = dishService.getByIdWithFlavor(id);
        return Result.success(dishVO);
    }

    @PutMapping
    @ApiOperation("修改菜品")
    public Result update(@RequestBody DishDTO dishDTO) {
        log.info("修改菜品：{}", dishDTO);
        cleanCache("dish_*");
        dishService.updateWithFlavor(dishDTO);
        return Result.success();
    }

    @GetMapping("/list")
    @ApiOperation("根据分类id查询菜品")
    public Result<List<DishVO>> getByIdWithFlavor(@RequestParam Long categoryId) {
        log.info("分类id:{}", categoryId);
        List<DishVO> dishVOList = dishService.getDishByCategoryId(categoryId);
        return Result.success(dishVOList);
    }

    private void cleanCache(String pattern) {
        Set keys = redisTemplate.keys(pattern);
        redisTemplate.delete(keys);
    }
}
