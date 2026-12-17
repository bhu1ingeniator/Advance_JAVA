package Driver;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import Entity.Student;

public class Insert {

	public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
		Student std = new Student(101, "Bhuvan", 22, "Mysore");
		
		Student std2 = new Student(102, "Emanuel", 21, "Mysore");
		Student std3 = new Student(103, "hemanth", 23, "Chamrajnagar");
		Student std4 = new Student(104, "jeevan", 22, "Mandya");
		Student std5 = new Student(105, "pavan", 24, "Banglore");
		
		transaction.begin();
		
//		entityManager.persist(std);
	
		entityManager.persist(std2);
		entityManager.persist(std3);
		entityManager.persist(std4);
		entityManager.persist(std5);
		transaction.commit();
	}
}
