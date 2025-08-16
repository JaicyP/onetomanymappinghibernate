package com.telusko.onetomanyhibo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;



/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Configuration configuration=new Configuration().configure()
        		.addAnnotatedClass(Student.class).addAnnotatedClass(Address.class);
        SessionFactory sf=configuration.buildSessionFactory();
        Session session=sf.openSession();
        Transaction tx=session.beginTransaction();
        
        Student s=new Student();
        s.setRollNo(10);
        s.setName("sam");
        s.setMarks(100);
        
        Address add1=new Address();
        add1.setAid(3);
        add1.setCity("pune");
        add1.setState("MH");
        add1.setStudent(s);
        session.save(add1);
        Address add2=new Address();
        add2.setAid(4);
        add2.setCity("chennai");
        add2.setState("TN");
        add2.setStudent(s);
        session.save(add2);
        List<Address> list=new ArrayList<Address>();
        list.add(add1);
        list.add(add2);
        s.setAddressList(list);
        session.save(s);
        
        tx.commit();
    }
}
