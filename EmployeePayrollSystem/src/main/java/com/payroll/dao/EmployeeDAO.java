package com.payroll.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.payroll.entity.Employee;
import com.payroll.util.HibernateUtil;

public class EmployeeDAO {

    public void saveEmployee(Employee emp) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(emp);

        tx.commit();
        session.close();
    }
}
