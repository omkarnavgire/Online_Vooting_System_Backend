package mypackage.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import mypackage.model.Candidate;
import mypackage.model.UserAdmin;
import mypackage.model.Voter;
import mypackage.repository.ICandidateRepo;
import mypackage.repository.IUserAdminRepo;
import mypackage.repository.IVoterRepo;

@RestController
@RequestMapping("/voter")
@CrossOrigin(origins = "*",methods = {RequestMethod.GET,RequestMethod.POST,RequestMethod.PUT,RequestMethod.DELETE},allowedHeaders = "*")
public class VoterController {
    private final IUserAdminRepo IUserAdminRepo;
	@Autowired
	IVoterRepo voterrepo; 
	
	@Autowired
	ICandidateRepo icandidaterepo;

    VoterController(IUserAdminRepo IUserAdminRepo) {
        this.IUserAdminRepo = IUserAdminRepo;
    }
//    @PostMapping("/register")
//    public ResponseEntity<?> registerVoter(@RequestBody Voter voter) {
//
//        try {
//            UserAdmin savedUser = IUserAdminRepo.save(voter.getUser());
//            voter.setUser(savedUser);
//            voter.setHasVoted(false);
//
//            Voter savedVoter = voterrepo.save(voter);
//
//            return ResponseEntity.ok(savedVoter);
//
//        } catch (Exception e) {
//            return ResponseEntity
//                    .status(HttpStatus.BAD_REQUEST)
//                    .body("Email already exists!");
//        }
//    }
//    
    
    
    @PostMapping("/register")
    public ResponseEntity<?> registerVoter(@RequestBody Voter voter) {

        try {

            UserAdmin savedUser = IUserAdminRepo.save(voter.getUser());
            voter.setUser(savedUser);
            voter.setHasVoted(false);
            voter.setVerified(false);

            Voter savedVoter = voterrepo.save(voter);

            return ResponseEntity.ok(savedVoter);

        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Registration failed: " + e.getMessage());
        }
    }

    @GetMapping("/email/{email}")
    public Voter findByEmail(@PathVariable("email") String email) {
        return voterrepo.findByUser_UserEmail(email)
                .orElseThrow(() -> new RuntimeException("Voter not found"));
    }
    
    @PostMapping("/vote")
    public String castVote(
            @RequestParam(name = "email") String email,
            @RequestParam(name = "candidateId") Integer candidateId) {

        Voter voter = voterrepo.findByUser_UserEmail(email)
                .orElseThrow(() -> new RuntimeException("Voter not found"));

        if (voter.isHasVoted()) {
            return "You have already voted";
        }

        Candidate candidate = icandidaterepo.findById(candidateId)
                .orElseThrow(() -> new RuntimeException("Candidate not found"));

        if (candidate.getVoteCount() == null) {
            candidate.setVoteCount(0);
        }

        candidate.setVoteCount(candidate.getVoteCount() + 1);
        voter.setHasVoted(true);

        icandidaterepo.save(candidate);
        voterrepo.save(voter);

        return "Vote cast Successfully!";
    }
}

