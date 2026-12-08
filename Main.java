package EntityMapping;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    static void main() {
        SessionFactory factory = new Configuration().configure("hibernateconfig.xml").addAnnotatedClass(Dept.class).addAnnotatedClass(Emp.class).buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Dept dept = new Dept("IT");
        Emp e1 = new Emp("Thor", "asgard@gmail.com", 50000, dept);
        Emp e2 = new Emp("Tony Stark", "jarves@gmail.com", 600000, dept);
        Emp e3 = new Emp("Steve Rogers", "winter@soldier.com", 5340, dept);

        dept.getEmployees().add(e1);
        dept.getEmployees().add(e2);
        dept.getEmployees().add(e3);

        session.persist(dept);
        session.persist(e1);
        session.persist(e2);
        session.persist(e3);

        tx.commit();
        session.close();
        factory.close();
        System.out.println("Department and Employees saved!");
    }
}
