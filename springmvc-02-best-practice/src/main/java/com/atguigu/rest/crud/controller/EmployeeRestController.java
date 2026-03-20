package com.atguigu.rest.crud.controller;


import com.atguigu.rest.crud.bean.Employee;
import com.atguigu.rest.crud.common.R;
import com.atguigu.rest.crud.service.EmployeeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin//跨域访问
@RequestMapping("/api/v1")
@Slf4j
@RestController
public class EmployeeRestController {
    @Autowired
    EmployeeService employeeService;


    //@RequestMapping(value = "/employee/{id}",method = RequestMethod.GET)
    @GetMapping("/employee/{id}")
    public R get(@PathVariable("id") Long id){
        Employee empById = employeeService.getEmpById(id);
        return R.ok(empById);
    }
    @PostMapping("/employee")
    public R add(@RequestBody Employee employee) {
        employeeService.addEmp(employee);
        return R.ok();
    }

    @PutMapping("/employee")
    public R update(@RequestBody Employee employee) {
        employeeService.updateEmp(employee);
        return R.ok();
    }

    //@RequestMapping(value = "/employee/{id}",method = RequestMethod.DELETE)
    @DeleteMapping("/employee/{id}")
    public R delete(@PathVariable("id") Long id){
        employeeService.deleteEmpById(id);
        return R.ok();
    }
    @GetMapping("/employees")
    public R all(){
        List<Employee> employees = employeeService.getList();
        return R.ok(employees);

    }
}
