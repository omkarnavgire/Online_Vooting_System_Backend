package mypackage.servicess;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mypackage.model.Election;
import mypackage.repository.IElectionRepo;

@Service
public class ElectionService {

    @Autowired
    private IElectionRepo electionRepo;

    public Election saveElection(Election election) {
        return electionRepo.save(election);
    }

    public List<Election> getAllElections() {
        return electionRepo.findAll();
    }

    public Election getElectionById(Integer id) {
        return electionRepo.findById(id).orElse(null);
    }

    public void deleteElection(Integer id) {
        electionRepo.deleteById(id);
    }
}
