package Entity;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;

@Entity
public class Department {

	@Id
	private int dep_ID;
	private String dep_Name;
	public int getDep_ID() {
		return dep_ID;
	}
	public void setDep_ID(int dep_ID) {
		this.dep_ID = dep_ID;
	}
	public String getDep_Name() {
		return dep_Name;
	}
	public void setDep_Name(String dep_Name) {
		this.dep_Name = dep_Name;
	}
	public Department(int dep_ID, String dep_Name) {
		super();
		this.dep_ID = dep_ID;
		this.dep_Name = dep_Name;
	}
	public Department() {
		super();
		// TODO Auto-generated constructor stub
	}
	@OneToMany
	private List<employee1> emp;
	public List<employee1> getEmp() {
		return emp;
	}
	public void setEmp(List<employee1> emp) {
		this.emp = emp;
	}
	
}
