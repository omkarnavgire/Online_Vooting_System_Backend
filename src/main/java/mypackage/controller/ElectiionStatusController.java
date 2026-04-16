package mypackage.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import mypackage.model.ElectionStatus;
import mypackage.servicess.ElectionStatusService;

@RestController
@RequestMapping("/api/election")
@CrossOrigin(origins = "*",methods = {RequestMethod.GET,RequestMethod.POST,RequestMethod.PUT,RequestMethod.DELETE},allowedHeaders = "*")
public class ElectiionStatusController {
	
	@Autowired
	ElectionStatusService electionStatusService;
	@GetMapping("/status")
	public ElectionStatus getStatus() {
		return electionStatusService.getStatus();
	}
	@PostMapping("/close")
	public String closeVoting() {
		electionStatusService.closeVoting();
		return "Voting Closed Successfully.....";
	}
	@PostMapping("/publish")
	public String publishResult() {
		electionStatusService.publishResult();
		return "Result Published Successfully.....";
	}
	@PostMapping("/open")
	public String openVoting() {
	    electionStatusService.openVoting();
	    return "Voting Reopened.";
	}

	@PostMapping("/hide")
	public String hideResult() {
	    electionStatusService.hideResult();
	    return "Result Hidden.";
	}
}
