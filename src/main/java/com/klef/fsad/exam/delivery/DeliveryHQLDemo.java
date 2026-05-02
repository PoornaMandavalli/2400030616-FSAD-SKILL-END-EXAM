package com.klef.fsad.exam.delivery;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;

public class DeliveryHQLDemo
{
   public static void main(String args[])
   {
       DeliveryHQLDemo demo = new DeliveryHQLDemo();
       demo.addDelivery();
       demo.deleteDelivery();
   }

   // ✅ INSERT (Persistent Object)
   public void addDelivery()
   {
       Configuration cfg = new Configuration();
       cfg.configure("hibernate.cfg.xml");

       SessionFactory sf = cfg.buildSessionFactory();
       Session session = sf.openSession();

       Scanner sc = new Scanner(System.in);

       Delivery d = new Delivery();   // Transient

       System.out.println("Enter Delivery ID:");
       d.setId(sc.nextInt());

       System.out.println("Enter Delivery Name:");
       d.setName(sc.next());

       System.out.println("Enter Delivery Date:");
       d.setDate(sc.next());

       System.out.println("Enter Delivery Status:");
       d.setStatus(sc.next());

       Transaction t = session.beginTransaction();

       session.persist(d);   // Persistent

       t.commit();

       System.out.println("Delivery Added Successfully");

       session.close();
       sf.close();
       sc.close();
   }

   // ✅ DELETE (HQL with Positional Parameter)
   public void deleteDelivery()
   {
       Configuration cfg = new Configuration();
       cfg.configure("hibernate.cfg.xml");

       SessionFactory sf = cfg.buildSessionFactory();
       Session session = sf.openSession();

       Transaction t = session.beginTransaction();

       Scanner sc = new Scanner(System.in);

       System.out.println("Enter Delivery ID to Delete:");
       int did = sc.nextInt();

       String hql = "delete from Delivery where id=?1";

       MutationQuery qry = session.createMutationQuery(hql);
       qry.setParameter(1, did);

       int n = qry.executeUpdate();

       t.commit();

       if(n > 0)
           System.out.println(n + " Delivery Deleted Successfully");
       else
           System.out.println("Delivery ID Not Found");

       session.close();
       sf.close();
       sc.close();
   }
}