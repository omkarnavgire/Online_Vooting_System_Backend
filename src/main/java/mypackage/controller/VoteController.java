package mypackage.controller;

import org.springframework.beans.factory.annotation.Autowired;
import mypackage.model.Voter;
import mypackage.repository.IVoterRepo;
import mypackage.servicess.ElectionStatusService;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import mypackage.model.Candidate;
import mypackage.model.ElectionStatus;
import mypackage.repository.ICandidateRepo;
import mypackage.repository.IElectionStatusRepo;
import mypackage.repository.IVoterRepo;

@RestController
@RequestMapping("/vote")
@CrossOrigin (origins = "*",methods = {RequestMethod.GET,RequestMethod.POST,RequestMethod.DELETE,RequestMethod.PUT},allowedHeaders = "*")
public class VoteController {

    @Autowired
    ICandidateRepo candidateRepo;
    
    @Autowired
    IVoterRepo voterRepo;
    
    @Autowired
    IElectionStatusRepo electionStatusRepo;
    
    @Autowired
    ElectionStatusService electionStatusService;
//    
//    @PostMapping("/cast/{candidateId}/{voterId}")
//    public String castVote(
//
//            @PathVariable("candidateId") Integer candidateId,
//
//            @PathVariable("voterId") Integer voterId
//    )
//    {
//
//        Voter voter = voterRepo.findById(voterId)
//
//                .orElseThrow(() ->
//                        new RuntimeException("Voter not found"));
//
//     
//        if (voter.isHasVoted()) {
//
//            return "Already Voted";
//
//        }
//
//        Candidate candidate = candidateRepo.findById(candidateId)
//
//                .orElseThrow(() ->
//                        new RuntimeException("Candidate not found"));
//
//        if (candidate.getVoteCount() == null)
//        {
//            candidate.setVoteCount(0);
//        }
//
//        candidate.setVoteCount(
//                candidate.getVoteCount() + 1
//        );
//
//        candidateRepo.save(candidate);
//
//        voter.setHasVoted(true);
//
//        voterRepo.save(voter);
//
//        return "Vote Cast Successfully 👍";
//    }
//    
    
    
    @PostMapping("/cast/{candidateId}/{voterId}")
    public String castVote(

            @PathVariable("candidateId") Integer candidateId,

            @PathVariable("voterId") Integer voterId
    )
    {

    	ElectionStatus status =
    	        electionStatusService.getStatus();

    	if (!status.isVotingOpen()) {

    	    return "Voting is Closed";

    	}

        Voter voter = voterRepo.findById(voterId)

                .orElseThrow(() ->
                        new RuntimeException("Voter not found"));
        if (voter.isHasVoted()) {

            return "Already Voted";

        }

        Candidate candidate = candidateRepo.findById(candidateId)

                .orElseThrow(() ->
                        new RuntimeException("Candidate not found"));

        if (candidate.getVoteCount() == null)
        {
            candidate.setVoteCount(0);
        }

        candidate.setVoteCount(
                candidate.getVoteCount() + 1
        );

        candidateRepo.save(candidate);

        voter.setHasVoted(true);

        voterRepo.save(voter);

        return "Vote Cast Successfully 👍";
    }
    
    @GetMapping("/count/{candidateId}")
    public Integer getVoteCount(@PathVariable("candidateId") Integer candidateId) {

        Candidate candidate = candidateRepo.findById(candidateId)
                .orElseThrow(() -> new RuntimeException("Candidate not found"));

        return candidate.getVoteCount();
    }
    
}


