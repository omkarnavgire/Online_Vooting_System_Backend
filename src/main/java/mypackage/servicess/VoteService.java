package mypackage.servicess;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mypackage.model.Candidate;
import mypackage.model.Election;
import mypackage.model.Vote;
import mypackage.repository.ICandidateRepo;
import mypackage.repository.IElectionRepo;
import mypackage.repository.IVote;

@Service
public class VoteService {
	
	@Autowired
	IVote ivoterepo;
	
	@Autowired 
	ICandidateRepo icandidaterepo;
	
	@Autowired
	IElectionRepo ielectionrepo;
	
	public Vote castVote(Integer userId,Integer candidateId,Integer electionId) {
		Vote vote = new Vote();
		vote.setVoteTime(LocalDateTime.now());
		Candidate candidate = icandidaterepo.findById(candidateId).orElse(null);
		Election election = ielectionrepo.findById(electionId).orElse(null);
		
		vote.setCandidate(candidate);
		vote.setElection(election);
		vote.setUserId(userId);
		
		return ivoterepo.save(vote);
		
	}
	public List<Vote> getAllVotes(){
		return ivoterepo.findAll();
	}
	public List<Vote> getVotesByElection(Integer electionId){
		return ivoterepo.findByElectionId(electionId);
	}
	
}
