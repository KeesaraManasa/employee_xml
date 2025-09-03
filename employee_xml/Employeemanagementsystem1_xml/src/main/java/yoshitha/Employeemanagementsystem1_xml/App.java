package yoshitha.Employeemanagementsystem1_xml;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {
        // Load Hibernate configuration file
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        // Create Employee object
        Employee e1 = new Employee();
        e1.setEid(2);
        e1.setEname("ABC");
        e1.setEsal(7000);
        e1.setEid(4);
        e1.setEname("AFG");
        e1.setEsal(9000);
        

        // Open Hibernate session
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // Save Employee
        session.save(e1);  // use save() instead of persist() for XML mapping

        // Commit transaction
        tx.commit();

        // Close resources
        session.close();
        factory.close();

        System.out.println("✅ Employee saved successfully!");
    }
}
