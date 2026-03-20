package com.atguigu.rest.crud.dao;

import com.atguigu.rest.crud.bean.Employee;

import java.util.List;

public interface EmployeeDao {
    Employee getEmpById(Long id);
    void addEmp(Employee employee);
    void updateEmp(Employee employee);
    void deleteEmpById(Long id);
    List<Employee> getList();
}
