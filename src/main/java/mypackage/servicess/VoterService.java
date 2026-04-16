package mypackage.servicess;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mypackage.model.Voter;
import mypackage.repository.IVote;
import mypackage.repository.IVoterRepo;

@Service
public class VoterService {

    private final IVote IVote;

    private final UserAdminService userAdminService;
	@Autowired
	IVoterRepo ivoterrepo;

    VoterService(UserAdminService userAdminService, IVote IVote) {
        this.userAdminService = userAdminService;
        this.IVote = IVote;
    }
	
	public Voter saveVoter(Voter voter) {
		return ivoterrepo.save(voter);
	}
	public List<Voter> getAllVoters(){
		return ivoterrepo.findAll();
	}
	public Voter getVoterById(Integer id) {
		return ivoterrepo.findById(id).orElse(null);
	}
	public void deleteVoter(Integer id) {
		ivoterrepo.deleteById(id);
	}
	public Voter veridyVoter(Integer id) {
		Voter voter = ivoterrepo.findById(id).orElse(null);
		if(voter !=null) {
			voter.setVerified(true);
			return ivoterrepo.save(voter);
			
		}
		return null;
	}

}
