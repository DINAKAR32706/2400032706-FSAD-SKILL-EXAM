package hibernate_project;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo
{
public static void main(String[] args)
{

Configuration cfg = new Configuration();
cfg.configure();

SessionFactory sf = cfg.buildSessionFactory();
Session session = sf.openSession();

Transaction tx = session.beginTransaction();


// I. INSERT RECORD USING PERSISTENT OBJECT

Ticket t = new Ticket();

t.setName("Train Ticket");
t.setDate(new Date());
t.setStatus("Booked");
t.setSource("Hyderabad");
t.setDestination("Chennai");

session.save(t);

System.out.println("Ticket Inserted Successfully");


// II. UPDATE USING HQL WITH POSITIONAL PARAMETERS

String hql = "update Ticket set name=?1 , status=?2 where id=?3";

Query q = session.createQuery(hql);

q.setParameter(1,"Flight Ticket");
q.setParameter(2,"Confirmed");
q.setParameter(3,1);

int n = q.executeUpdate();

System.out.println(n + " Record Updated Using HQL");


tx.commit();

session.close();
sf.close();
}
}