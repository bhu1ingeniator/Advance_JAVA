package Driver;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import Entity.Account;
import Entity.Bank;

public class FetchAll {

public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
		List<Account> res = entityManager.createQuery("select a from Account a ", Account.class).getResultList();
		
		
		if(res.isEmpty()) {
			System.out.println("Details Not found");
		}else {
			for(Account acc: res) {
			Bank bank = acc.getBank();
			
			System.out.println("Account No: "+ acc.getAcc_ID());
			System.out.println("Account Holder Name: "+ acc.getAcc_HolderName());
			System.out.println("Balance: "+acc.getAcc_Balance());
			System.out.println("Bank Name: "+ bank.getBank_Name());
			System.out.println("************************************");
		}
}
}
}
