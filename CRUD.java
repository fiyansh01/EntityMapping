package EntityMapping;

import org.hibernate.SessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.boot.spi.EffectiveMappingDefaults;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.internal.FetchMementoBasicStandard;

import java.util.List;


public class CRUD {
    static void main() {

        SessionFactory factory = new Configuration().configure("hibernateconfig.xml").addAnnotatedClass(Employee.class).buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // Fetch all employees
        List<Employee> employees = session.createQuery("FROM Employee", Employee.class).list();
        employees.forEach(System.out::println);

        // Fetch employees earning more than 30,000
        List<Employee> employees1 = session.createQuery("FROM Employee WHERE salary > 30000", Employee.class).list();
        employees.forEach(System.out::println);

        // Fetch employees in descending salary order
        List<Employee> employees2 = session.createQuery("FROM Employee ORDER BY salary DESC", Employee.class).list();
        employees2.forEach(System.out::println);

        //Find the highest salary
        Double maxSalary = session.createQuery("SELECT MAX(salary) FROM Employee ", Double.class).uniqueResult();
        System.out.println("Highest salary : " + maxSalary);

        // Count Employees
        Long count = session.createQuery("SELECT COUNT(*) FROM Employee ", Long.class).uniqueResult();
        System.out.println("Total Employees: " + count);

        // Fetch employees whose names start with A
        List<Employee> employees3 = session.createQuery("FROM Employee WHERE name LIKE 'A%'", Employee.class).list();
        employees3.forEach(System.out::println);
        Employee emp = new Employee(
                "Dr Doom",
                "doom@gmail.com",
               5500,
                "IT"
        );
        session.persist(emp);
        tx.commit();
        session.close();
        System.out.println("Employee Inserted Successfully");

        // READ
        session = factory.openSession();
        Employee employee = session.find(Employee.class, 1);
        System.out.println("Employeee Details: " + employee);
        session.close();

        // UPDATE
        session = factory.openSession();
        tx = session.beginTransaction();

        Employee empUpdate = session.find(Employee.class, 1);
        if(empUpdate != null){
            empUpdate.setSalary(60000);
            empUpdate.setDepartment("Avengers");
        }
        tx.commit();
        session.close();
        System.out.println("Employee Updated Successfully");

        // DELETE
        session = factory.openSession();
        tx = session.beginTransaction();

        Employee empDelete = session.find(Employee.class, 1);
        if(empDelete != null){
            session.remove(empDelete);
        }
        tx.commit();
        session.close();
        System.out.println("Employee Deleted Successfully!");
        factory.close();

    }
}
