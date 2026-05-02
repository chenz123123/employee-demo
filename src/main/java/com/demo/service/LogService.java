package com.demo.service;

import com.demo.entity.OperationLog;
import com.demo.mapper.OperationLogMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class LogService {

    private final OperationLogMapper logMapper;

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void recordLog(String action, Long empId) {
        OperationLog log = new OperationLog();
        log.setAction(action);
        log.setEmpId(empId);
        log.setOperateTime(LocalDateTime.now());
        logMapper.insert(log);
        System.out.println("日志已记录，事务独立提交");
    }
}