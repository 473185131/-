package com.bk.mapper;

import com.bk.annotation.AutoFill;
import com.bk.dto.DishPageQueryDTO;
import com.bk.entity.Dish;
import com.bk.enumeration.OperationType;
import com.bk.vo.DishVO;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface DishMapper {
    @Select("select count(*) from dish where catgoryId=#{id}")
    Integer countByDishId(Long id);

    Page<DishVO> findByPage(DishPageQueryDTO dishPageQueryDTO);



    @AutoFill(value = OperationType.INSERT)
    void insertDish(Dish dish);

    List<Dish> getStatusById(List<Long> ids);

    void deleteByIds(List<Long> ids);

    @AutoFill(value = OperationType.UPDATE)
    @Update("update dish set status=#{status},update_time=#{updateTime},update_user=#{updateUser} where id=#{id}")
    void changeDishStatus(Dish dish);

    void update(Dish dish);

    @Select("select * from dish where id = #{id}")
    Dish getById(Long id);

    @Select("select d.category_id,d.create_time,d.create_user,d.description,d.id,d.image,d.name,price,d.status,d.update_time,d.update_user FROM dish d left join category c on d.category_id=c.id WHERE d.category_id = #{categoryId} ")
    List<DishVO> getDishByCategoryId(Long categoryId);

    @Select("select * from dish where status=#{status} and category_id=#{categoryId}")
    List<Dish> SelectDishList(Dish dish);
}
