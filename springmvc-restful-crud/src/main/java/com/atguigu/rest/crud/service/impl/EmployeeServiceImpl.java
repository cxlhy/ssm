package com.atguigu.rest.crud.service.impl;

import com.atguigu.rest.crud.bean.Employee;
import com.atguigu.rest.crud.dao.EmployeeDao;
import com.atguigu.rest.crud.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;


@Service//要求controller只能调service
public class EmployeeServiceImpl implements EmployeeService {
    @Autowired
    EmployeeDao employeeDao;//包装
    @Override
    public Employee getEmpById(Long id) {
        Employee employee = employeeDao.getEmpById(id);
        return employee;
    }

    @Override
    public void addEmp(Employee employee) {
        employeeDao.addEmp(employee);
    }

    @Override
    public void updateEmp(Employee employee) {
        //防止null处理
        /*1.查询数据库原来值
        *
        * */
        Long id = employee.getId();
        if(id==null){
            return;
        }
        Employee empById = employeeDao.getEmpById(id);
        if(StringUtils.hasText(employee.getName())){//是否为不为空
            empById.setName(employee.getName());
        }
        if(StringUtils.hasText(employee.getEmail())){
            empById.setEmail(employee.getEmail());
        }
        if(StringUtils.hasText(employee.getGender())){
            empById.setGender(employee.getGender());
        }
        if(StringUtils.hasText(employee.getAddress())){
            empById.setAddress(employee.getAddress());
        }
        if(employee.getAge() != null){
            empById.setAge(employee.getAge());
        }
        if(employee.getSalary() != null){
            empById.setSalary(employee.getSalary());
        }


        employeeDao.updateEmp(empById);
    }

    @Override
    public void deleteEmpById(Long id) {
        employeeDao.deleteEmpById(id);
    }

    @Override
    public List<Employee> getList() {
        return employeeDao.getList();
    }
}
