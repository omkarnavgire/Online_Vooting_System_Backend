package mypackage.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import mypackage.model.Vote;

public interface IVote extends JpaRepository<Vote, Integer>{
	List<Vote> findByElectionId(Integer electionId);

}
