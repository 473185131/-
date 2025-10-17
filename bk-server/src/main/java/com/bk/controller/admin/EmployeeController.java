package com.bk.controller.admin;

import com.bk.constant.JwtClaimsConstant;
import com.bk.dto.EmployeeDTO;
import com.bk.dto.EmployeeLoginDTO;
import com.bk.dto.EmployeePageQueryDTO;
import com.bk.entity.Employee;
import com.bk.properties.JwtProperties;
import com.bk.result.PageResult;
import com.bk.result.Result;
import com.bk.service.EmployeeService;
import com.bk.utils.JwtUtil;
import com.bk.vo.EmployeeLoginVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@Slf4j
@RequestMapping("/admin/employee")
@Api(tags = "员工相关接口")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private JwtProperties jwtProperties;

    @PostMapping("/login")
    public Result<EmployeeLoginVO> login(@RequestBody EmployeeLoginDTO employeeLoginDTO) {
        log.info("员工登录:{}", employeeLoginDTO);
        Employee employee = employeeService.login(employeeLoginDTO);
        Map<String, Object> claims = new HashMap<>();
        claims.put(JwtClaimsConstant.EMP_ID, employee.getId());
        //创建jwt令牌
        String jwt = JwtUtil.createJWT(jwtProperties.getAdminSecretKey(),
                jwtProperties.getAdminTtl(),
                claims);
        //封装jwt
        EmployeeLoginVO employeeLoginVO = new EmployeeLoginVO();
        employeeLoginVO.setId(employee.getId());
        employeeLoginVO.setName(employee.getName());
        employeeLoginVO.setUserName(employee.getUsername());
        employeeLoginVO.setToken(jwt);
        return Result.success(employeeLoginVO);
    }

    // 查询员工信息
    @GetMapping("/page")
    @ApiOperation("员工分页查询")
    public Result<PageResult> page(EmployeePageQueryDTO employeePageQueryDTO) {
        log.info("员工分页查询，参数为：{}", employeePageQueryDTO);
        PageResult pageResult = employeeService.pageQuery(employeePageQueryDTO);
        return Result.success(pageResult);
    }

    // 添加新员工
    @PostMapping
    @ApiOperation(value = "添加新员工", notes = "添加新的员工信息")
    public Result<EmployeeDTO> addEmployee(@RequestBody EmployeeDTO employeeDTO) {
        log.info("添加新员工: {}", employeeDTO);
        employeeService.add(employeeDTO);
        return Result.success();
    }

    @PostMapping("/status/{status}")
    @ApiOperation("修改员工状态")
    public Result save(@PathVariable Integer status, Long id) {
        log.info("启用禁用员工账号：{}，{}", status, id);
        employeeService.changeStatus(status, id);
        return Result.success();
    }

    //根据id查询员工
    @GetMapping("/{id}")
    @ApiOperation("根据员工id查询信息")
    public Result<Employee> getById(@PathVariable Long id) {
        Employee employee = employeeService.getById(id);
        return Result.success(employee);
    }

    // 更新员工信息
    @PutMapping
    @ApiOperation(value = "更新员工信息", notes = "根据员工ID更新员工信息")
    public Result<EmployeeDTO> updateEmployee(@RequestBody EmployeeDTO employeeDTO) {
        log.info("更新员工信息: {}", employeeDTO);
        employeeService.update(employeeDTO);
        return Result.success();
    }

    @PostMapping("/logout")
    @ApiOperation("员工退出登录")
    public Result<EmployeeDTO> logout() {
        return Result.success();
    }

    @DeleteMapping
    @ApiOperation(value = "删除员工", notes = "根据员工ID删除员工")
    public Result<Integer> deleteEmployee(Long id) {
        System.out.println("删除员工id"+id);
        employeeService.deleteEmployee(id);
        return Result.success();
    }


}
