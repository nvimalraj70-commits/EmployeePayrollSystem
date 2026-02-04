package com.payroll.service;

import com.payroll.dao.EmployeeDAO;
import com.payroll.entity.Employee;

public class PayrollService {

    public void processPayroll(Employee emp) {

        double netSalary =
                emp.getBasicSalary() +
                emp.getAllowance() -
                emp.getDeduction();

        emp.setNetSalary(netSalary);

        EmployeeDAO dao = new EmployeeDAO();
        dao.saveEmployee(emp);
    }
}
