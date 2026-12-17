package Driver;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import Entity.Student;

public class Delete {

public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
		transaction.begin();
		
		Student std = entityManager.find(Student.class, 105);
		
		if(std!=null) {
			entityManager.remove(std);
			System.out.println("student data deleted");
		}else {
			System.out.println("student data found Not");
		}
		
		transaction.commit();
}
}

// WAJP to insert ,delete, update,fetch to the table employee using hibernate

