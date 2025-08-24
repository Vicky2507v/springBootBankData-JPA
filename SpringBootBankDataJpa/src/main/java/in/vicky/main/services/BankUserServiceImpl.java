package in.vicky.main.services;
import in.vicky.main.repository.BankRepository;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.vicky.main.entities.BankUser;

@Service
public class BankUserServiceImpl implements BankUserService {
	
	@Autowired
	private BankRepository bankRepository;
	
	// insert
	
	@Override
	public boolean addBankUser(BankUser bankUser) {
		boolean status = false;
		
		try {
				bankRepository.save(bankUser);
				status = true;
			}
		catch(Exception e) {
			e.printStackTrace();
			status = false;
		}
		return false;
	}
	
	// select * 
	
	@Override
	public List<BankUser> getAllBankUserDetail() {
		
		return bankRepository.findAll();
	}

	// update 
	
	@Override
	public boolean updateBankUser(int id, int balance) {
		boolean status = false;

		try {
			 // Step 1: Find the user by id
	        Optional<BankUser> optionalUser = bankRepository.findById(id);

	        if (optionalUser.isPresent()) {
	            BankUser bankUser = optionalUser.get();

	            // Step 2: Update the balance
	            bankUser.setBalance(balance);

	            // Step 3: Save back to DB
	            bankRepository.save(bankUser);
	            return true;
	        } else {
	            System.out.println("User not found with id: " + id);
	            return false;
	        }
			
		}catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	// delete 
	
	@Override
	public boolean deleteBankUser(int id) {
		boolean status=false;
		try {
				bankRepository.deleteById(id);
				status = true;
		}catch(Exception e) {
			e.printStackTrace();
			status = false;
		}
		return false;
	}
}
