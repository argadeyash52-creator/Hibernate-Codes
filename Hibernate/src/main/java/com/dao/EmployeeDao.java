package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Employee;

import java.util.List;

public class EmployeeDao {

    // ✅ SessionFactory only once
    private static SessionFactory sf;

    static {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Employee.class);
        sf = cfg.buildSessionFactory();
    }

    // ================= CREATE =================
    public void insertData(Employee e) {

        Session ss = sf.openSession();
        Transaction tr = ss.beginTransaction();

//        ss.save(e);   // or persist()
        ss.persist(e);

        tr.commit();
        ss.close();

        System.out.println("Data Inserted Successfully");
    }

    // ================= READ by ID =================
    public Employee getById(int id) {

        Session ss = sf.openSession();
        Employee emp = ss.get(Employee.class, id);
        ss.close();

        return emp;
    }

    // ================= READ ALL =================
    public List<Employee> getAllData() {

        Session ss = sf.openSession();
        List<Employee> list =
                ss.createQuery("from Employee", Employee.class).list();
        ss.close();

        return list;
    }

    // ================= UPDATE =================
    public void updateData(Employee e) {

        Session ss = sf.openSession();
        Transaction tr = ss.beginTransaction();

//        ss.update(e);
        ss.merge(e);

        tr.commit();
        ss.close();

        System.out.println("Data Updated Successfully");
    }

    // ================= DELETE =================
    public void deleteData(Employee e) {

        Session ss = sf.openSession();
        Transaction tr = ss.beginTransaction();

//        ss.delete(e);
        ss.remove(e);

        tr.commit();
        ss.close();

        System.out.println("Data Deleted Successfully");
    }
}
