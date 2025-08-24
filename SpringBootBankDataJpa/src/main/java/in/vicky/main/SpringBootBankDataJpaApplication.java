package in.vicky.main;

import in.vicky.main.entities.BankUser;
import in.vicky.main.services.BankUserService;
import in.vicky.main.services.BankUserServiceImpl;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringBootBankDataJpaApplication {

    private final BankUserServiceImpl bankUserServiceImpl; // 

    SpringBootBankDataJpaApplication(BankUserServiceImpl bankUserServiceImpl) {
        this.bankUserServiceImpl = bankUserServiceImpl;
    }

	public static void main(String[] args) {
		ApplicationContext context =  SpringApplication.run(SpringBootBankDataJpaApplication.class, args);
		BankUserService bankService = context.getBean(BankUserServiceImpl.class);
		
		// Insert 
		
//		BankUser bankUser = new BankUser();
//
//		bankUser.setName("Rajiv");
//		bankUser.setBalance(4000);
//		bankUser.setBranch("pune");
//
//		
//		boolean status = bankService.addBankUser(bankUser);
//		
//		if(!status) {
//			System.out.println("Inserted !!");
//		}else {
//			System.out.println("Try again !!");
//		}
		
		// Select * 
		
//		List<BankUser> list_User= bankService.getAllBankUserDetail();
//		for(BankUser bu: list_User) {
//			
//			if(bu!=null) {
//				
//				System.out.println("Id: "+bu.getId() );
//				System.out.println("Name: "+bu.getName());
//				System.out.println("Balance: "+bu.getBalance());
//				System.out.println("Branch: "+bu.getBranch());	
//				System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-");
//				
//			}
//		}
		
		// update 
		
//		boolean status = bankService.updateBankUser(1, 25650);
//		
//		if(status) {
//			System.out.println("updated !!");
//		}else {
//			System.out.println("try agian !!");
//		}
		
		// delete
		
		boolean status = bankService.deleteBankUser(3);
		
		if(!status) {
			System.out.println("Deleted ");
		}else {
			System.out.println("try again ");
		}
		
	}
}
