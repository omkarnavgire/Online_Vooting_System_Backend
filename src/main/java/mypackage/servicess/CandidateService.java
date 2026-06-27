package mypackage.servicess;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mypackage.model.Candidate;
import mypackage.repository.ICandidateRepo;
@Service
public class CandidateService {
	@Autowired
	ICandidateRepo icandidaterepo;
	
	public Candidate saveCandidate(Candidate candidate) {
		return icandidaterepo.save(candidate);
	}
	
	public List<Candidate> getAllCandidates(){
		return icandidaterepo.findAll();
	}
	
	public Candidate getCandidateById(Integer id) {
		return icandidaterepo.findById(id).orElse(null);
	}
	public void deleteCandidate(Integer id) {
		icandidaterepo.deleteById(id);
	}
	
	public List<Candidate> getResults(){
		return icandidaterepo.findAll();
		
	}

}
