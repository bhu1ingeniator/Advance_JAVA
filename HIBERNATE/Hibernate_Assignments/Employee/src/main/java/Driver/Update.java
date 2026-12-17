package Driver;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import Entity.Employee;

public class Update {

	public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
		transaction.begin();
		
		Employee emp = entityManager.find(Employee.class,103 );
		
		if(emp!=null) {
			emp.setName("Emanuel");
			emp.setPhnum(1234567834);
			emp.setRole("backend");
		}else {
			System.out.println("employee not found!");
		}
		transaction.commit();
	}
}
