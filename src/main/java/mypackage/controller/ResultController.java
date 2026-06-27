package mypackage.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mypackage.model.Candidate;
import mypackage.repository.ICandidateRepo;

@RestController
@RequestMapping("/result")
public class ResultController {
	
	@Autowired
	ICandidateRepo  candidateRepo;
	
	@GetMapping("/all")
	public List<Candidate> getResults(){
		return candidateRepo.findAll();
	}

}



//
//package mypackage.controller;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import mypackage.model.Candidate;
//import mypackage.repository.ICandidateRepo;
//
//@RestController
//@RequestMapping("/result")
//public class ResultController {
//
//    @Autowired
//    ICandidateRepo candidateRepo;
//
//    @GetMapping("/all")
//    public List<Candidate> getResults() {
//
//        return candidateRepo.findAll();
//
//    }
//}