package Driver;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import Entity.Employee;

public class FetchById {

public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
		transaction.begin();
		
		Employee emp = entityManager.find(Employee.class, 101);
		
		if(emp!=null) {
			System.out.println("ID: "+emp.getID());
			System.out.println("Name: "+emp.getName());
			System.out.println("role: "+emp.getRole());
			System.out.println("phnum "+emp.getPhnum());
		}else {
			System.out.println("employee data unavailable!");
		}
		
		transaction.commit();
	}
}
