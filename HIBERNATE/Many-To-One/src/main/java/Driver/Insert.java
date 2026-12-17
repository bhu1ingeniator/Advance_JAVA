package Driver;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import Entity.Account;
import Entity.Bank;

public class Insert {

	public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
		Bank b = new Bank(4, "Canara");
		Account acc = new Account(106, "Preethu", 565000);
		
		acc.setBank(b);
		
		transaction.begin();
		
		entityManager.persist(b);
		entityManager.persist(acc);
		transaction.commit();
	}
}
