package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {

        // Creating SessionFactory
        SessionFactory sf = new Configuration().configure().buildSessionFactory();

        // Opening Session
        Session session = sf.openSession();

        // INSERT OPERATION
        Transaction tx = session.beginTransaction();

        Supplier s = new Supplier();
        s.setName("ABC Suppliers");
        s.setDescription("Electronics Supplier");
        s.setStatus("Active");
        s.setDate(new Date());

        session.save(s);

        tx.commit();

        System.out.println("Supplier Inserted Successfully");

        // UPDATE OPERATION
        Transaction tx2 = session.beginTransaction();

        Supplier sup = session.get(Supplier.class, 1); // get record by ID
        sup.setName("Updated Supplier");
        sup.setStatus("Inactive");

        session.update(sup);

        tx2.commit();

        System.out.println("Supplier Updated Successfully");

        session.close();
        sf.close();
    }
}