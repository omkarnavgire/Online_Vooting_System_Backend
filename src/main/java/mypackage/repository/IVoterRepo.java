package mypackage.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import mypackage.model.Voter;

public interface IVoterRepo extends JpaRepository<Voter, Integer>{
	
//	Optional<Voter> findByUser_User_email(String user_email);
	
	Optional<Voter> findByUser_UserEmail(String userEmail);


}
