package com.atguigu.rest.crud;
import java.math.BigDecimal;

import com.atguigu.rest.crud.bean.Employee;
import com.atguigu.rest.crud.dao.EmployeeDao;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EmployeeDaoTest {
    @Autowired
    EmployeeDao employeeDao;
    @Test
    void testEmployeeDao(){
        /*Employee employeeId = employeeDao.getEmpById(1L);
        System.out.println("employeeId="+employeeId);*/

        /*Employee employee = new Employee();
        employee.setId(17L);
        employee.setName("李四22");
        employee.setAge(10);
        employee.setEmail("aaa4");
        employee.setGender("男");
        employee.setAddress("下次顶顶顶");
        employee.setSalary(new BigDecimal("0.1"));*/
//2024 新版idea报错的 指定一下lombok版本号 <version>${lombok.version}</version>

        employeeDao.deleteEmpById(6L);
    }
}
