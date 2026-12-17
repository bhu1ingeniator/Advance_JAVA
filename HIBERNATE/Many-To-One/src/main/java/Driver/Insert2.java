package Driver;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import Entity.Account;
import Entity.Bank;

public class Insert2 {

public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
		Account acc = new Account(105, "Darshan", 5000000);
		
		Bank b = entityManager.find(Bank.class, 2);
		
		acc.setBank(b);
		
		transaction.begin();
		entityManager.persist(acc);
		transaction.commit();
}
}
