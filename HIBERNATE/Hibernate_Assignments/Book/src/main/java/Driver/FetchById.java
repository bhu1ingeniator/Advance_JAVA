package Driver;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import Entity.Book;

public class FetchById {

public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
		transaction.begin();
		
		Book bk = entityManager.find(Book.class, 1);
		
		if(bk!=null) {
			System.out.println("Id:"+bk.getB_Id());
			System.out.println("Author:"+bk.getAuthor());
			System.out.println("title:"+bk.getTitle());
			System.out.println("price:"+bk.getPrice());
		}else {
			System.out.println("book not found");
		}
		
			
		transaction.commit();
}
}
