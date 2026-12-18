package task;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;

public class HibernateTask
{

    public static void main(String[] args)
    {
        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("TaskDb");
             EntityManager em = emf.createEntityManager())
        {

            em.getTransaction().begin();
            for (String text : List.of("hello", "hibernate", "java", "postgres", "okten"))
            {
                em.persist(Word.builder().value(text).build());
            }
            em.getTransaction().commit();

            List<String> values = em
                    .createQuery("select w.value from Word w", String.class)
                    .getResultList();
            System.out.println("Words: " + values);

            em.getTransaction().begin();
            em.persist(Car.builder().model("Toyota Camry").type(CarType.SEDAN).power(181).price(28000.0).year(2021).build());
            em.persist(Car.builder().model("VW Golf").type(CarType.HATCHBACK).power(150).price(24000.0).year(2020).build());
            em.persist(Car.builder().model("BMW X5").type(CarType.SUV).power(340).price(65000.0).year(2022).build());
            em.persist(Car.builder().model("Ford Mustang").type(CarType.COUPE).power(450).price(48000.0).year(2019).build());
            em.persist(Car.builder().model("Ford F-150").type(CarType.PICKUP).power(400).price(45000.0).year(2023).build());
            em.getTransaction().commit();

            em.createQuery("from Car", Car.class).getResultList().forEach(System.out::println);
        }
    }
}
