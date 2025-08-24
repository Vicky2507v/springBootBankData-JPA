package in.vicky.main.services;

import java.util.List;

import in.vicky.main.entities.BankUser;
// It contains CRUD Operations method 
public interface BankUserService {
	
	// insertion operation 
	public boolean addBankUser(BankUser bankUser);
	// selection operation
	public List<BankUser> getAllBankUserDetail();
	// updatation operation 
	public boolean updateBankUser(int id, int balance);
	// deletation operation 
	public boolean deleteBankUser(int id);

	
}
