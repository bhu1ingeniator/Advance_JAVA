package Driver;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import Entity.Department;
import Entity.employee1;

public class Update {

public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();

		
		Department dept = entityManager.find(Department.class, 1);
		
		if(dept!=null) {
			List<employee1> list = dept.getEmp();
			
			for(employee1 emp:list) {
				if(emp.getEmp_ID()==107) {
					transaction.begin();
					emp.setEmp_Name("Balaji P ");
					entityManager.merge(emp);
					transaction.commit();
					System.out.println("Employee Details Updated sucssesfully");		
				}
			}
		}else {
				System.out.println("Dept Not found");
			}
			
		}
}
