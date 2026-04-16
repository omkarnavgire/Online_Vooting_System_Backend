package mypackage.servicess;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mypackage.model.ElectionStatus;
import mypackage.repository.IElectionStatusRepo;

@Service
public class ElectionStatusService {

    @Autowired
    private IElectionStatusRepo repository;

    public ElectionStatus getStatus() {

        return repository.findById(1L).orElseGet(() -> {

            ElectionStatus status = new ElectionStatus();
            status.setId(1L);
            status.setVotingOpen(false);
            status.setResultPublished(false);

            return repository.save(status);
        });
    }

    public void openVoting() {

        ElectionStatus status = getStatus();
        status.setVotingOpen(true);
        repository.save(status);
    }

    public void closeVoting() {

        ElectionStatus status = getStatus();
        status.setVotingOpen(false);
        repository.save(status);
    }

    public void publishResult() {

        ElectionStatus status = getStatus();
        status.setResultPublished(true);
        repository.save(status);
    }

    public void hideResult() {

        ElectionStatus status = getStatus();
        status.setResultPublished(false);
        repository.save(status);
    }
}