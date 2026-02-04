package com.payroll.main;

import java.util.Scanner;

import com.payroll.entity.Employee;
import com.payroll.service.PayrollService;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Employee emp = new Employee();

        System.out.print("Enter Employee Name: ");
        emp.setName(sc.nextLine());

        System.out.print("Enter Basic Salary: ");
        emp.setBasicSalary(sc.nextDouble());

        System.out.print("Enter Allowance: ");
        emp.setAllowance(sc.nextDouble());

        System.out.print("Enter Deduction: ");
        emp.setDeduction(sc.nextDouble());

        PayrollService service = new PayrollService();
        service.processPayroll(emp);

        System.out.println("Payroll processed successfully!");
        System.out.println("Net Salary: " + emp.getNetSalary());

        sc.close();
    }
}
