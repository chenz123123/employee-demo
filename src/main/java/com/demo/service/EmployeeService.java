package com.demo.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.demo.dto.EmployeeDTO;
import com.demo.entity.Employee;
import com.demo.exception.BusinessException;
import com.demo.mapper.EmployeeMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// ... existing code ...

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeMapper employeeMapper;
    private final LogService logService;

    // 新增员工（普通事务）
    @Transactional(rollbackFor = Exception.class)
    public void addEmployee(EmployeeDTO dto) {
        Employee emp = new Employee();
        emp.setName(dto.getName());
        emp.setAge(dto.getAge());
        emp.setPosition(dto.getPosition());
        employeeMapper.insert(emp);
        // 记录日志（独立事务）
        logService.recordLog("ADD_EMP", emp.getId());
    }

    // 更新员工 + 事务传播演示：主业务回滚，日志仍然提交
    @Transactional(rollbackFor = Exception.class)
    public void updateEmployee(EmployeeDTO dto) {
        Employee emp = employeeMapper.selectById(dto.getId());
        if (emp == null) {
            throw new BusinessException("员工不存在");
        }
        emp.setName(dto.getName());
        emp.setAge(dto.getAge());
        emp.setPosition(dto.getPosition());
        employeeMapper.updateById(emp);

        // 记录日志（独立事务）
        logService.recordLog("UPDATE_EMP", dto.getId());

        // 模拟业务异常：如果年龄 < 0，触发回滚（但上面的日志不会回滚）
        if (dto.getAge() != null && dto.getAge() < 0) {
            throw new BusinessException("年龄不能为负数");
        }
    }

    public Employee getEmployee(Long id) {
        return employeeMapper.selectById(id);
    }

    public void deleteEmployee(Long id) {
        employeeMapper.deleteById(id);
        logService.recordLog("DELETE_EMP", id);
    }
}