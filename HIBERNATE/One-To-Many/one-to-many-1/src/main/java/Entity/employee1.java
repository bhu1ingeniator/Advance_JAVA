package Entity;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class employee1 {

	@Id
	private int Emp_ID;
	private String Emp_Name;
	private int Emp_Exp;
	public int getEmp_ID() {
		return Emp_ID;
	}
	public void setEmp_ID(int emp_ID) {
		Emp_ID = emp_ID;
	}
	public String getEmp_Name() {
		return Emp_Name;
	}
	public void setEmp_Name(String emp_Name) {
		Emp_Name = emp_Name;
	}
	public int getEmp_Exp() {
		return Emp_Exp;
	}
	public void setEmp_Exp(int emp_Exp) {
		Emp_Exp = emp_Exp;
	}
	public employee1(int emp_ID, String emp_Name, int emp_Exp) {
		super();
		Emp_ID = emp_ID;
		Emp_Name = emp_Name;
		Emp_Exp = emp_Exp;
	}
	public employee1() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}
