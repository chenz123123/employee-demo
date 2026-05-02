package com.demo.controller;

import com.demo.config.IdempotentTokenManager;
import com.demo.dto.EmployeeDTO;
import com.demo.dto.Result;
import com.demo.entity.Employee;
import com.demo.exception.BusinessException;
import com.demo.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employee")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;
    private final IdempotentTokenManager tokenManager;

    @PostMapping
    @Operation(summary = "新增员工（幂等）")
    public Result<Long> addEmployee(
            @RequestHeader(value = "Idempotent-Token", required = false) String token,
            @RequestBody EmployeeDTO dto) {

        // 幂等校验：token 不能为空且必须有效
        if (token == null || !tokenManager.isValidAndRemove(token)) {
            throw new BusinessException("重复提交或Token无效");
        }
        employeeService.addEmployee(dto);
        return Result.ok();
    }

    @PutMapping
    @Operation(summary = "更新员工（演示事务传播）")
    public Result<Void> updateEmployee(@RequestBody EmployeeDTO dto) {
        if (dto.getId() == null) {
            throw new BusinessException("员工ID不能为空");
        }
        employeeService.updateEmployee(dto);
        return Result.ok();
    }

    @GetMapping("/{id}")
    @Operation(summary = "查询员工")
    public Result<Employee> getEmployee(@PathVariable Long id) {
        Employee emp = employeeService.getEmployee(id);
        if (emp == null) throw new BusinessException("员工不存在");
        return Result.ok(emp);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除员工")
    public Result<Void> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return Result.ok();
    }
}