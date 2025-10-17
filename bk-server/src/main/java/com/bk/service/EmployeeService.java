package com.bk.service;

import com.bk.dto.EmployeeDTO;
import com.bk.dto.EmployeeLoginDTO;
import com.bk.dto.EmployeePageQueryDTO;
import com.bk.entity.Employee;
import com.bk.result.PageResult;

public interface EmployeeService {
    Employee login(EmployeeLoginDTO employeeLoginDTO);

    void add(EmployeeDTO employeeDTO);

    PageResult pageQuery(EmployeePageQueryDTO employeePageQueryDTO);

    void update(EmployeeDTO employeeDTO);

    void changeStatus(Integer status, Long id);

    Employee getById(Long id);

    void deleteEmployee(Long id);
}
