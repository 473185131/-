package com.bk.mapper;

import com.bk.annotation.AutoFill;
import com.bk.dto.SetmealDTO;
import com.bk.dto.SetmealPageQueryDTO;
import com.bk.entity.Setmeal;
import com.bk.entity.SetmealDish;
import com.bk.enumeration.OperationType;
import com.bk.vo.DishItemVO;
import com.bk.vo.SetmealVO;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface SetMealMapper {
    @Select("select count(*) from setmeal where categoryId=#{id}")
    Integer countByMealId(Long id);

    List<Long> getSetmealsByDishId(Long id);

    void updateSetMealStatus(List<Long> mealsIdList);

    List<Long> getSetmealsByDishIds(List<Long> ids);

    @AutoFill(value = OperationType.INSERT)
    void insertSetmeal(Setmeal setmeal);

    void insertBatch(List<SetmealDish> setmealDishList);

    Page<SetmealVO> pageSetmeal(SetmealPageQueryDTO setmealPageQueryDTO);

    @Update("update setmeal set status=#{status},update_time=#{updateTime},update_user=#{updateUser} where id=#{id}")
    @AutoFill(value = OperationType.UPDATE)
    void changeSetmealStatus(Setmeal setmeal);

    @Select("SELECT d.status " +
            "FROM dish d " +
            "JOIN setmeal_dish sd ON d.id = sd.dish_id " +
            "JOIN setmeal s ON sd.setmeal_id = s.id " +
            "WHERE s.id = #{id} ")
    List<Integer> getDishStatusBy(Long id);

    void batchDelete(List<Long> ids);

    @Select("select * from setmeal where id=#{id}")
    Setmeal getsetmealById(Long id);

    @AutoFill(value = OperationType.UPDATE)
    void updateSetMeal(Setmeal setmeal);

    @Delete("delete from setmeal_dish where setmeal_id=#{setmealId}")
    void deleteSetMealDishById(Long setmealId);

    List<Setmeal> list(Setmeal setmeal);

    @Select("select sd.name, sd.copies, d.image, d.description " +
            "from setmeal_dish sd left join dish d on sd.dish_id = d.id " +
            "where sd.setmeal_id = #{setmealId} ")
    List<DishItemVO> selectDishById(Long id);
}
