package mypackage.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import mypackage.model.Candidate;
import mypackage.model.Election;
import mypackage.repository.ICandidateRepo;
import mypackage.repository.IElectionRepo;
import mypackage.servicess.CandidateService;

@RestController
@RequestMapping("/candidate")
@CrossOrigin(origins = "*",methods = {RequestMethod.GET,RequestMethod.POST,RequestMethod.PUT,RequestMethod.DELETE},allowedHeaders = "*")
public class CandidateController {

    private final ICandidateRepo ICandidateRepo;
	@Autowired
	CandidateService candidateservice;

    CandidateController(ICandidateRepo ICandidateRepo) {
        this.ICandidateRepo = ICandidateRepo;
    }
	
    @PostMapping("/save")
    public Candidate saveCandidate(@RequestBody Candidate candidate) {
        return candidateservice.saveCandidate(candidate);
    }
    
//	@PostMapping("/save")
//	public Candidate saveCandidate(
//			@RequestParam("name") String name,
//			@RequestParam("party") String party,
//			@RequestParam("symbol") String symbol,
//			@RequestParam("electionId") Integer electionId,
//			@RequestParam("photo") MultipartFile file
//			)throws IOException{
//		String fileName = file.getOriginalFilename();
//		String uploadDir = "uploads/";
//		
//		File uploadPath = new File(uploadDir);
//		if(!uploadPath.exists()) {
//			uploadPath.mkdirs();
//		}
//		Files.copy(file,getInputStream(),Paths.get(uploadDir + fileName),
//				StandardCopyOption.REPLACE_EXISTING);
//		
//		Election election = IElectionRepo.findById(electionId).get();
//		
//		Candidate candidate = new Candidate();
//		candidate.setName(name);
//		candidate.setParty(party);
//		candidate.setSymbol(symbol);
//		candidate.setElection(election);
//		candidate.setPhoto(fileName);
//		
//		return ICandidateRepo.save(candidate);
//	}
	@GetMapping("/all")
	public List<Candidate> getAllCandidates(){
		return candidateservice.getAllCandidates();
	}
	@GetMapping("/get/{id}")
	public Candidate getCandidateById(@PathVariable("id") Integer id) {
		return candidateservice.getCandidateById(id);
	}
	@DeleteMapping("/delete/{id}")
	public String deleteCandidate(@PathVariable("id") Integer id) {
		candidateservice.deleteCandidate(id);
		return "Candidate Delete Successfully.....!👍";
	}
	
	
	@GetMapping("/results")
	public List<Candidate> getResults() {
	    return candidateservice.getResults();
	}
}
