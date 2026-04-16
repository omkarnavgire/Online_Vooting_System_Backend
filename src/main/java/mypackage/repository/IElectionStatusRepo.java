package mypackage.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import mypackage.model.ElectionStatus;

public interface IElectionStatusRepo extends JpaRepository<ElectionStatus, Long>{
	

}
