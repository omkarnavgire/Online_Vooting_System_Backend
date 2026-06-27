//package mypackage.controller;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestMethod;
//import org.springframework.web.bind.annotation.RestController;
//
//import mypackage.model.Election;
//import mypackage.servicess.ElectionService;
//
//@RestController
//@RequestMapping("/election")
//@CrossOrigin(origins = "*",methods = {RequestMethod.GET,RequestMethod.POST,RequestMethod.PUT,RequestMethod.DELETE},allowedHeaders = "*")
//public class ElectionController {
//	@Autowired
//	ElectionService electionservice;
//	
//	@PostMapping("/save")
//	public Election saveElectionI(@RequestBody Election election) {
//		return electionservice.saveElection(election);
//	}
//	@GetMapping("/all")
//	public List<Election> getAllElections(){
//		return electionservice.getAllElections();
//	}
//	@GetMapping("/{id}")
//	public Election getElection(@PathVariable Integer id) {
//		return electionservice.getElectionById(id);
//	}
//	@DeleteMapping("/delete/{id}")
//	public String deleteElection(@PathVariable Integer id) {
//		electionservice.deleteElection(id);
//		return "Election Delete Successfully......👍";
//	}
//}


package mypackage.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import mypackage.model.Election;
import mypackage.repository.IElectionRepo;
import mypackage.servicess.ElectionService;

@RestController
@RequestMapping("/election")
@CrossOrigin(
origins = "*",
methods = {
RequestMethod.GET,
RequestMethod.POST,
RequestMethod.PUT,
RequestMethod.DELETE
	},
allowedHeaders = "*")

public class ElectionController {

@Autowired
ElectionService electionservice;

@Autowired
IElectionRepo electionRepo;

@PostMapping("/save")
public Election saveElectionI(
        @RequestBody Election election) {

    return electionservice
            .saveElection(election);
	}

@GetMapping("/all")
public List<Election> getAllElections() {

    return electionservice
            .getAllElections();
	}

@GetMapping("/{id}")
public Election getElection(
        @PathVariable Integer id) {

    return electionservice
            .getElectionById(id);
	}

@DeleteMapping("/delete/{id}")
public String deleteElection(
        @PathVariable Integer id) {

    electionservice.deleteElection(id);

    return "Election Delete Successfully 👍";
}

@PostMapping("/publish-result/{id}")
public String publishResult(
        @PathVariable Integer id) {

    Election election =
            electionRepo.findById(id)
            .orElseThrow(() ->
                    new RuntimeException(
                            "Election Not Found"));
            
    election.setResultPublished(true);

    electionRepo.save(election);

    return "Result Published Successfully";
	}

@GetMapping("/status/{id}")
public Election getStatus(
        @PathVariable Integer id) {

    return electionRepo.findById(id)
            .orElseThrow(() ->
                    new RuntimeException(
                            "Election Not Found" ) );
                   
           
					}

@GetMapping("/status")
public Election getStatus() {

    return electionservice.getAllElections()
            .stream()
            .findFirst()
            .orElse(null);
}

@PostMapping("/publish-result")
public String publishResult() {

    Election election =
            electionservice.getAllElections()
            .stream()
            .findFirst()
            .orElseThrow(() ->
                new RuntimeException("Election Not Found"));

    election.setStatus("RESULT_PUBLISHED");

    electionservice.saveElection(election);

    return "Result Published Successfully";
}


		}

