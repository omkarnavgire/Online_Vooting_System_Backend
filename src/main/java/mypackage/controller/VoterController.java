package mypackage.controller;
import mypackage.model.Email;


import mypackage.servicess.EmailService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

import mypackage.security.JwtUtil;
import mypackage.model.Candidate;
import mypackage.model.UserAdmin;
import mypackage.model.Voter;
import mypackage.repository.ICandidateRepo;
import mypackage.repository.IUserAdminRepo;
import mypackage.repository.IVoterRepo;

@RestController
@RequestMapping("/voter")
//@CrossOrigin(origins = "*",methods = {RequestMethod.GET,RequestMethod.POST,RequestMethod.PUT,RequestMethod.DELETE},allowedHeaders = "*")
@CrossOrigin(
        origins = "http://localhost:3000"
)
public class VoterController {
    private final IUserAdminRepo IUserAdminRepo;
	@Autowired
	IVoterRepo voterrepo; 
	
	@Autowired
	ICandidateRepo icandidaterepo;
	
	@Autowired
	EmailService emailService;
	
	@Autowired
	PasswordEncoder passwordEncoder;

    VoterController(IUserAdminRepo IUserAdminRepo) {
        this.IUserAdminRepo = IUserAdminRepo;
    }    
    
    @PostMapping("/register1")
    public ResponseEntity<?> registerVoter1(@RequestBody Voter voter) {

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
 
    @PostMapping("/register")
    public ResponseEntity<?> registerVoter(
            @RequestBody Voter voter) {

        try {
        	
            String autoPassword =
                    emailService.generatePassword(8);

            voter.getUser().setUserPassword(
                    autoPassword
            );

            voter.getUser().setUserRole("VOTER");

            voter.getUser().setStatus("ACTIVE");

            UserAdmin savedUser =
                    IUserAdminRepo.save(
                            voter.getUser()
                    );

            voter.setUser(savedUser);

            voter.setHasVoted(false);

            voter.setVerified(false);

            Voter savedVoter =
                    voterrepo.save(voter);

            Email e = new Email();

            e.setEmail_address(
                    voter.getUser().getUserEmail()
            );

            e.setSubject(
                    "Online Voting Registration"
            );

            e.setMessage(

            	    "<div style='font-family:Arial;padding:20px;'>"

            	    + "<h1 style='color:green;'>🗳️ Online Voting System</h1>"

            	    + "<hr>"

            	    + "<h2>Hello Voter 👋</h2>"

            	    + "<p>"
            	    + "Your registration has been completed successfully."
            	    + "</p>"

            	    + "<p>"
            	    + "Now you can login securely and cast your vote."
            	    + "</p>"

            	    + "<div style='background:#f2f2f2;"
            	    + "padding:15px;"
            	    + "border-radius:10px;'>"

            	    + "<h3 style='color:blue;'>🔐 Login Details</h3>"

            	    + "<p><b>Email :</b> "
            	    + voter.getUser().getUserEmail()
            	    + "</p>"

            	    + "<p><b>Password :</b> "
            	    + autoPassword
            	    + "</p>"

            	    + "</div>"

            	    + "<br>"

            	    + "<p style='color:red;'>"
            	    + "⚠️ Please do not share your password with anyone."
            	    + "</p>"

            	    + "<p>"
            	    + "Thank you for registering in the "
            	    + "<b>Online Voting System</b>."
            	    + "</p>"

            	    + "<br>"

            	    + "<h3 style='color:green;'>✅ Happy Voting</h3>"

            	    + "<hr>"

            	    + "<p>"
            	    + "Regards,<br>"
            	    + "Online Voting Team"
            	    + "</p>"

            	    + "</div>"
            	);

            
            try {

                emailService.sendmail(e);

            } catch (Exception mailError) {

                System.out.println(mailError.getMessage());

            }
            
            return ResponseEntity.ok(
            	    "Registration Successful"
            	);

        } catch (Exception ex) {

            ex.printStackTrace();

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Registration Failed");
        }
    }
    
    
    @CrossOrigin(origins = "http://localhost:3000")    
    
    @PostMapping("/login")
    public ResponseEntity<?> loginVoter(

            @RequestParam String email,

            @RequestParam String password) {

        try {

            Voter voter =
                    voterrepo
                    .findByUser_UserEmail(email)
                    .orElseThrow(() ->
                            new RuntimeException(
                                    "Invalid Email"
                            )
                    );

            String dbPassword =
                    voter.getUser()
                         .getUserPassword();

            if (!dbPassword.equals(password)) {

                return ResponseEntity
                        .status(HttpStatus.UNAUTHORIZED)
                        .body("Wrong Password");
            }

            String token =
                    JwtUtil.generateToken(email);

            Map<String, Object> response =
                    new HashMap<>();

            response.put("token", token);

            response.put("voter", voter);

            return ResponseEntity.ok(response);

        } catch (Exception ex) {

            ex.printStackTrace();

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Login Failed");
        }
    }
    @GetMapping("/all")
    public List<Voter> getAllVoters() {

        return voterrepo.findAll();

    }
    @GetMapping("/status")
     public List<Voter> getalVoters(){
    	return voterrepo.findAll();
    }
}
    
    