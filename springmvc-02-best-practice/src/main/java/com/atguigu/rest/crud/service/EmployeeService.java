package com.atguigu.rest.crud.service;

import com.atguigu.rest.crud.bean.Employee;

import java.util.List;

public interface EmployeeService {
    Employee getEmpById(Long id);
    void addEmp(Employee employee);
    void updateEmp(Employee employee);
    void deleteEmpById(Long id);
    List<Employee> getList();
}
