package com.atguigu.rest.crud.service;

import com.atguigu.rest.crud.bean.Employee;

public interface EmployeeService {
    Employee getEmpById(Long id);
    void addEmp(Employee employee);
    void updateEmp(Employee employee);
    void deleteEmpById(Long id);
}
