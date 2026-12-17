package Driver;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import Entity.Account;
import Entity.Bank;

public class FetchById {

public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
		Account acc = entityManager.find(Account.class, 101);
		
		if(acc!=null) {
			Bank bank = acc.getBank();
			
			System.out.println("Account Details:");
			System.out.println("Account No: "+ acc.getAcc_ID());
			System.out.println("Account Holder Name: "+ acc.getAcc_HolderName());
			System.out.println("Balance: "+acc.getAcc_Balance());
			System.out.println("Bank Name: "+ bank.getBank_Name());
		}else {
			System.out.println("details not found");
		}
		}
}
