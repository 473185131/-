package com.bk.mapper;

import com.bk.annotation.AutoFill;
import com.bk.dto.EmployeeLoginDTO;
import com.bk.dto.EmployeePageQueryDTO;
import com.bk.entity.Employee;
import com.bk.enumeration.OperationType;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

@Mapper
public interface EmployeeMapper {
    @Select("select * from employee where username=#{username}")
    Employee getByUsername(String username);

    @Insert("INSERT INTO employee (username, name, password, phone, sex, id_number, status, create_time, update_time, create_user, update_user) " +
            "VALUES (#{username}, #{name}, #{password}, #{phone}, #{sex}, #{idNumber}, #{status}, #{createTime}, #{updateTime}, #{createUser}, #{updateUser})")
    @AutoFill(value = OperationType.INSERT)
    void insert(Employee employee);

    Page<Employee> pageQuery(EmployeePageQueryDTO employeePageQueryDTO);

    @Update("UPDATE employee SET " +
            "username = #{username}, " +
            "name = #{name}, " +
            "password = #{password}, " +
            "phone = #{phone}, " +
            "sex = #{sex}, " +
            "id_number = #{idNumber}, " +
            "status = #{status}, " +
            "update_time = #{updateTime}, " +
            "update_user = #{updateUser} " +
            "WHERE id = #{id}")
    @AutoFill(value = OperationType.UPDATE)
    void update(Employee employee);

    @Update("update employee set status=#{status} where id=#{id}")
    @AutoFill(value = OperationType.UPDATE)
    void changeStatus(Employee employee);

    @Select("select * from employee where id=#{id}")
    Employee getById(Long id);

    @Delete("delete from employee where id=#{id}")
    void deleteEmployee(Long id);
}
