package mypackage.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import mypackage.model.Election;

public interface IElectionRepo extends JpaRepository<Election, Integer> {

}
