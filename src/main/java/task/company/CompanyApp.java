package task.company;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;

public class CompanyApp
{

    public static void main(String[] args)
    {
        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("CompanyDb"))
        {
            SessionFactory sessionFactory = emf.unwrap(SessionFactory.class);

            try (Session session = sessionFactory.openSession())
            {
                Transaction tx = session.beginTransaction();

                Department it = new Department("IT");
                it.addEmployee(new Employee("Oleh Melnyk", 3500.0));
                it.addEmployee(new Employee("Anna Lysenko", 4200.0));
                it.addEmployee(new Employee("Taras Kravets", 2800.0));

                Department hr = new Department("HR");
                hr.addEmployee(new Employee("Iryna Savchenko", 2300.0));
                hr.addEmployee(new Employee("Bohdan Tkachenko", 2600.0));

                Department finance = new Department("Finance");
                finance.addEmployee(new Employee("Yulia Moroz", 3100.0));
                finance.addEmployee(new Employee("Dmytro Rudenko", 3900.0));

                session.persist(it);
                session.persist(hr);
                session.persist(finance);

                tx.commit();
            }

            try (Session session = sessionFactory.openSession())
            {
                String departmentName = "IT";
                List<Employee> byDepartment = session.createQuery(
                                "select e from Employee e where e.department.name = :dept", Employee.class)
                        .setParameter("dept", departmentName)
                        .getResultList();
                System.out.println("Employees of department " + departmentName + ":");
                byDepartment.forEach(e -> System.out.println("  " + e));

                double minSalary = 2800.0;
                List<Employee> jpql = session.createQuery(
                                "select e from Employee e where e.salary >= :min order by e.name desc", Employee.class)
                        .setParameter("min", minSalary)
                        .getResultList();
                System.out.println("JPQL: salary >= " + minSalary + ", name DESC:");
                jpql.forEach(e -> System.out.println("  " + e));

                CriteriaBuilder cb = session.getCriteriaBuilder();
                CriteriaQuery<Employee> cq = cb.createQuery(Employee.class);
                Root<Employee> root = cq.from(Employee.class);
                cq.select(root)
                        .where(cb.greaterThanOrEqualTo(root.<Double>get("salary"), minSalary))
                        .orderBy(cb.desc(root.get("name")));
                List<Employee> criteria = session.createQuery(cq).getResultList();
                System.out.println("Criteria: salary >= " + minSalary + ", name DESC:");
                criteria.forEach(e -> System.out.println("  " + e));
            }
        }
    }
}

