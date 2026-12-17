package Driver;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import Entity.Department;
import Entity.employee1;

public class FetchById {

	public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
		Department department = entityManager.find(Department.class, 1);
		
		if(department!=null) {
			System.out.println("Department Details");
			System.out.println("Dept_ID:"+department.getDep_ID());
			System.out.println("Dept_Name:"+department.getDep_Name());
			
			List<employee1> list = department.getEmp();
			
			for(employee1 emp1 :list) {
				System.out.println("Emp1_Id:"+emp1.getEmp_ID());
				System.out.println("Emp1_Name:"+emp1.getEmp_Name());
				System.out.println("Emp1_Exp:"+emp1.getEmp_Exp());
				System.out.println("**********************************");
			}
		}
			else {
				System.out.println("Employee details not found");
			}
		}
		
		
	}
