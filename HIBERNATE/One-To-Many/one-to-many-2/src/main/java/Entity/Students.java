package Entity;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Students {

	@Id
	private int Std_ID;
	private String Std_Name;
	private String Std_Gender;
	private int Std_Age;
	private long Std_PhnNum;
	public int getStd_ID() {
		return Std_ID;
	}
	public void setStd_ID(int std_ID) {
		Std_ID = std_ID;
	}
	public String getStd_Name() {
		return Std_Name;
	}
	public void setStd_Name(String std_Name) {
		Std_Name = std_Name;
	}
	public String getStd_Gender() {
		return Std_Gender;
	}
	public void setStd_Gender(String std_Gender) {
		Std_Gender = std_Gender;
	}
	public int getStd_Age() {
		return Std_Age;
	}
	public void setStd_Age(int std_Age) {
		Std_Age = std_Age;
	}
	public long getStd_PhnNum() {
		return Std_PhnNum;
	}
	public void setStd_PhnNum(long std_PhnNum) {
		Std_PhnNum = std_PhnNum;
	}
	public Students(int std_ID, String std_Name, String std_Gender, int std_Age, long std_PhnNum) {
		super();
		Std_ID = std_ID;
		Std_Name = std_Name;
		Std_Gender = std_Gender;
		Std_Age = std_Age;
		Std_PhnNum = std_PhnNum;
	}
	public Students() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}
