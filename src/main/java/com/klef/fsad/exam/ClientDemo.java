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
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Course c = new Course();
        c.setName("Yeswanth");
        c.setDescription("FSAD Course");
        c.setDate(new Date());
        c.setStatus("Active");

        session.save(c);

        tx.commit();

        int id = c.getId();

        Course c2 = session.get(Course.class,id);

        System.out.println("ID:"+c2.getId());
        System.out.println("Name:"+c2.getName());
        System.out.println("Description:"+c2.getDescription());
        System.out.println("Status:"+c2.getStatus());

        session.close();
        sf.close();
    }
}