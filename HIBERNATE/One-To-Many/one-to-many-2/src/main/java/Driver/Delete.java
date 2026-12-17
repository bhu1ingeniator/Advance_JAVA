package Driver;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import Entity.Students;

public class Delete {

public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
		Students students = entityManager.find(Students.class, 2);
		
		if(students!=null) {
			transaction.begin();
			entityManager.remove(students);
			}else {
				System.out.println("Students details found not");
			}
			transaction.commit();
			System.out.println("Students details deleted");
		}
}
