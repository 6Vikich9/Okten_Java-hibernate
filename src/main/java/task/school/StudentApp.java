package task.school;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.ArrayList;
import java.util.List;

public class StudentApp
{

    public static void main(String[] args)
    {
        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("SchoolDb")) {
            SessionFactory sessionFactory = emf.unwrap(SessionFactory.class);
            List<Long> ids = new ArrayList<>();

            try (Session session = sessionFactory.openSession())
            {
                Transaction tx = session.beginTransaction();
                List<Student> students = List.of(
                        new Student("Ivan Petrenko", 19, 1),
                        new Student("Olena Koval", 20, 2),
                        new Student("Andrii Shevchenko", 21, 3),
                        new Student("Maria Bondar", 18, 1));
                for (Student s : students)
                {
                    session.persist(s);
                    ids.add(s.getId());
                }
                tx.commit();
            }

            try (Session session = sessionFactory.openSession())
            {
                for (Long id : ids)
                {
                    Student s = session.get(Student.class, id);
                    System.out.println("get(" + id + ") -> " + s);
                }
                System.out.println("get(999) -> " + session.get(Student.class, 999L));
            }
        }
    }
}

