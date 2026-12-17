package Driver;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import Entity.Book;

public class Insert {

public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
		Book book1 = new Book(1,"Emanuel","Originals",500);
		Book book2 = new Book(2,"Hemanth","the lifeChemist",400);
		Book book3 = new Book(3,"shakeshpear","the 2Rules of life",600);
		Book book4= new Book(4,"Unknown","not ment togethere",1000);
		Book book5 = new Book(5,"cristean","life of unemployeed",2200);
		
		transaction.begin();
		
		entityManager.persist(book1);
		entityManager.persist(book2);
		entityManager.persist(book3);
		entityManager.persist(book4);
		entityManager.persist(book5);
		
		System.out.println("data inserted");
		transaction.commit();
		
}
}
