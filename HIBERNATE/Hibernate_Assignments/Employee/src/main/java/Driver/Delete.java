package Driver;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import Entity.Employee;

public class Delete {

public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
		transaction.begin();
		
		Employee emp = entityManager.find(Employee.class, 105);
		if(emp!=null) {
			entityManager.remove(emp);
		}else {
			System.out.println("employee not found!");
		}
		
		transaction.commit();
}
}
