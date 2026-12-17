package Driver;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import Entity.Adhar;
import Entity.Person;

public class Insert {

	public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
//		Person p1 = new Person(1, "Bhuvan", "Mysore", 22);
		Person p2 = new Person(2, "hemanth", "chamrajnagar", 24);
		Person p3 = new Person(3, "Emanuel", "palestine", 21);
		Person p4 = new Person(4, "jeevan", "hassan", 22);
		Person p5 = new Person(5, "basavanna", "mandya", 23);
		
		
//		Adhar a1 = new Adhar(1, 123456789012l);
		Adhar a2 = new Adhar(2, 234567801623l);
		Adhar a3 = new Adhar(3, 987346572834l);
		Adhar a4 = new Adhar(4, 201145872937l);
		Adhar a5 = new Adhar(5, 202285672534l);
		
		
//		p1.setAdhar(a1);
		
		p2.setAdhar(a2);
		p3.setAdhar(a3);
		p4.setAdhar(a4);
		p5.setAdhar(a5);
		
		transaction.begin();
		
//		entityManager.persist(a1);
//		entityManager.persist(p1);
		
		entityManager.persist(a2);
		entityManager.persist(p2);
		entityManager.persist(a3);
		entityManager.persist(p3);
		entityManager.persist(a4);
		entityManager.persist(p4);
		entityManager.persist(a5);
		entityManager.persist(p5);
		
		
		System.out.println("Person data are inserted successfully");
		transaction.commit();
		
		
		
	}
	
}
