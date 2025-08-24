package in.vicky.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.vicky.main.entities.BankUser;

public interface BankRepository extends JpaRepository<BankUser, Integer> {
	// StudentRepository is interface which extends JpaRepository interface.
}
