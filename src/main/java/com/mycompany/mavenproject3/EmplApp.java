/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.mavenproject3;

import java.util.ArrayList;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class EmplApp {
     public static void main(String[] args){
     Empl E1 = new Empl();
     E1.setEmp_id(1);
     E1.setEmp_name("Amir");
     
     Empl E2 = new Empl();
     E2.setEmp_id(2);
     E2.setEmp_name("Vivek");
     
     Task t1 = new Task();
     t1.setTask_id(100);
     t1.setTask_name("Azure");
     
     Task t2 = new Task();
     t2.setTask_id(101);
     t2.setTask_name("Aws"); 
     
    List<Empl> list1 = new ArrayList<Empl>();
    list1.add(E1);
    list1.add(E2);
    
    List<Task> list2 = new ArrayList<Task>();
    list2.add(t1);
    list2.add(t2);
    
    E1.setT(list2);
    t2.setE(list1);
     
    SessionFactory sf = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    Session s = sf.getCurrentSession();
    Transaction tx = null;

 try {
    tx = s.beginTransaction();  // ✔️ FIXED

    s.save(E1);
    s.save(E2);
    
    s.save(t1);
    s.save(t2);

    tx.commit();
 } catch (Exception e) {
    if (tx != null) tx.rollback();
    e.printStackTrace();
 }

     }
}
