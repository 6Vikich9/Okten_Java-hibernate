package task.school;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;

public class SchoolApp
{

    public static void main(String[] args)
    {
        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("SchoolDb")) {
            SessionFactory sessionFactory = emf.unwrap(SessionFactory.class);

            try (Session session = sessionFactory.openSession())
            {
                Transaction tx = session.beginTransaction();

                Course java = new Course("Java", "Core Java and OOP");
                Course hibernate = new Course("Hibernate", "ORM with Hibernate and JPA");
                Course sql = new Course("SQL", "Relational databases and SQL");
                session.persist(java);
                session.persist(hibernate);
                session.persist(sql);

                Student ivan = new Student("Ivan Petrenko", 19, 1);
                Student olena = new Student("Olena Koval", 20, 2);
                Student andrii = new Student("Andrii Shevchenko", 21, 3);
                Student maria = new Student("Maria Bondar", 18, 1);

                ivan.addCourse(java);
                ivan.addCourse(hibernate);
                olena.addCourse(java);
                andrii.addCourse(hibernate);
                andrii.addCourse(sql);
                maria.addCourse(sql);

                session.persist(ivan);
                session.persist(olena);
                session.persist(andrii);
                session.persist(maria);

                tx.commit();
            }

            try (Session session = sessionFactory.openSession())
            {
                String hql = "select s from Student s join s.enrolledCourses c "
                        + "where c.name = :courseName order by s.name";

                for (String courseName : List.of("Java", "Hibernate", "SQL"))
                {
                    List<Student> students = session.createQuery(hql, Student.class)
                            .setParameter("courseName", courseName)
                            .getResultList();
                    System.out.println("Students on course '" + courseName + "':");
                    students.forEach(s -> System.out.println("  " + s));
                }
            }
        }
    }
}
