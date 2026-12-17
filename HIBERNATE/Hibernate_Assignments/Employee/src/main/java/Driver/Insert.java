package Driver;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import Entity.Employee;

public class Insert {

	public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
		Employee emp1 = new Employee(101,"xavier","data-Analyst",1786243598);
		Employee emp2 = new Employee(102,"jordon-cox","frontend-dev",765322818);
		Employee emp3= new Employee(103,"adithya","backend-dev",735546628);
		Employee emp4= new Employee(104,"sourav","tester",938263933);
		Employee emp5= new Employee(105,"danish","HR",1843527177);
		
		transaction.begin();
		
		entityManager.persist(emp1);
		entityManager.persist(emp2);
		entityManager.persist(emp3);
		entityManager.persist(emp4);
		entityManager.persist(emp5);
		
		transaction.commit();
		
	}
}
