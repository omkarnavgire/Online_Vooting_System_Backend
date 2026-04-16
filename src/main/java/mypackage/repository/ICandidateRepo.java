package mypackage.repository;

import mypackage.model.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ICandidateRepo extends JpaRepository<Candidate, Integer> {

}
