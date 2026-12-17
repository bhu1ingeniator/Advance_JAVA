package Entity;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

@Entity
public class Account {

	@Id
	private int Acc_ID;
	private String Acc_HolderName;
	private int Acc_Balance;
	public int getAcc_ID() {
		return Acc_ID;
	}
	public void setAcc_ID(int acc_ID) {
		Acc_ID = acc_ID;
	}
	public String getAcc_HolderName() {
		return Acc_HolderName;
	}
	public void setAcc_HolderName(String acc_HolderName) {
		Acc_HolderName = acc_HolderName;
	}
	public int getAcc_Balance() {
		return Acc_Balance;
	}
	public void setAcc_Balance(int acc_Balance) {
		Acc_Balance = acc_Balance;
	}
	public Account(int acc_ID, String acc_HolderName, int acc_Balance) {
		super();
		Acc_ID = acc_ID;
		Acc_HolderName = acc_HolderName;
		Acc_Balance = acc_Balance;
	}
	public Account() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	@ManyToOne
	private Bank bank;
	public Bank getBank() {
		return bank;
	}
	public void setBank(Bank bank) {
		this.bank = bank;
	}
	
}
