package com.bk.mapper;


import com.bk.annotation.AutoFill;
import com.bk.dto.CategoryDTO;
import com.bk.dto.CategoryPageQueryDTO;
import com.bk.entity.Category;
import com.bk.enumeration.OperationType;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.*;

import java.util.List;


@Mapper
public interface CategoryMapper {

    @Insert("insert into category(type,name,sort,status,create_time,update_time,create_user,update_user) " +
            "values(#{type},#{name},#{sort},#{status},#{createTime},#{updateTime},#{createUser},#{updateUser})")
    @AutoFill(value = OperationType.INSERT)
    void add(Category category);

    Page<Category> pageQuery(CategoryPageQueryDTO categoryPageQueryDTO);

    @Update("update category set status=#{status},update_time = #{updateTime}, update_user = #{updateUser} where id=#{id}")
    @AutoFill(value = OperationType.UPDATE)
    void changeStatus(Category category);

    @Delete("delete from category where id=#{id}")
    void deleteById(Long id);

    @Select("select * from category where type=#{type}")
    List<Category> getByType(String type);

    @Update("UPDATE category SET type = #{type}, name = #{name}, sort = #{sort}, status = #{status}, " +
            "update_time = #{updateTime}, update_user = #{updateUser} WHERE id = #{id}")
    @AutoFill(value = OperationType.UPDATE)
    void updateCategory(Category category);

    @Select("select * from category")
    List<Category> selectByTypeId();
}
