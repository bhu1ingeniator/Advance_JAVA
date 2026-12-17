package Entity;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Bank {

	@Id
	private int Bank_ID;
	private String Bank_Name;
	public int getBank_ID() {
		return Bank_ID;
	}
	public void setBank_ID(int bank_ID) {
		Bank_ID = bank_ID;
	}
	public String getBank_Name() {
		return Bank_Name;
	}
	public void setBank_Name(String bank_Name) {
		Bank_Name = bank_Name;
	}
	public Bank(int bank_ID, String bank_Name) {
		super();
		Bank_ID = bank_ID;
		Bank_Name = bank_Name;
	}
	public Bank() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}
