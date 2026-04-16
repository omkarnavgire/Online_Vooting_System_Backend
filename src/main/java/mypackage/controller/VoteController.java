package mypackage.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import mypackage.model.Candidate;
import mypackage.repository.ICandidateRepo;

@RestController
@RequestMapping("/vote")
@CrossOrigin (origins = "*",methods = {RequestMethod.GET,RequestMethod.POST,RequestMethod.DELETE,RequestMethod.PUT},allowedHeaders = "*")
public class VoteController {

    @Autowired
    ICandidateRepo candidateRepo;

    @PostMapping("/cast/{candidateId}")
    public String castVote(@PathVariable("candidateId") Integer candidateId) {

        Candidate candidate = candidateRepo.findById(candidateId)
                .orElseThrow(() -> new RuntimeException("Candidate not found"));

        if (candidate.getVoteCount() == null) {
            candidate.setVoteCount(0);
        }

        candidate.setVoteCount(candidate.getVoteCount() + 1);

        candidateRepo.save(candidate);

        return "Vote Cast Successfully 👍";
    }
    
    @GetMapping("/count/{candidateId}")
    public Integer getVoteCount(@PathVariable("candidateId") Integer candidateId) {

        Candidate candidate = candidateRepo.findById(candidateId)
                .orElseThrow(() -> new RuntimeException("Candidate not found"));

        return candidate.getVoteCount();
    }
    
}


