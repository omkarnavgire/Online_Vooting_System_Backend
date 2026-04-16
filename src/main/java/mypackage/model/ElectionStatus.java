//package mypackage.model;
//
//import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import jakarta.persistence.Table;
//
//@Entity
//@Table(name = "ElectionStatus")
//public class ElectionStatus {
//	@Id
//	@GeneratedValue(strategy =GenerationType.IDENTITY)
//	private Long id;
//	
//	private boolean votingOpen;
//	private boolean resultPublished;
//	
//	public ElectionStatus() {
//		super();
//		// TODO Auto-generated constructor stub
//	}
//	public ElectionStatus(Long id, boolean votingOpen, boolean resultPublished) {
//		super();
//		this.id = id;
//		this.votingOpen = votingOpen;
//		this.resultPublished = resultPublished;
//	}
//	public Long getId() {
//		return id;
//	}
//	public void setId(Long id) {
//		this.id = id;
//	}
//	public boolean isVotingOpen() {
//		return votingOpen;
//	}
//	public void setVotingOpen(boolean votingOpen) {
//		this.votingOpen = votingOpen;
//	}
//	public boolean isResultPublished() {
//		return resultPublished;
//	}
//	public void setResultPublished(boolean resultPublished) {
//		this.resultPublished = resultPublished;
//	}
//
//}




package mypackage.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Election-Status")
public class ElectionStatus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private boolean votingOpen;
    private boolean resultPublished;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public boolean isVotingOpen() {
        return votingOpen;
    }

    public void setVotingOpen(boolean votingOpen) {
        this.votingOpen = votingOpen;
    }

    public boolean isResultPublished() {
        return resultPublished;
    }

    public void setResultPublished(boolean resultPublished) {
        this.resultPublished = resultPublished;
    }
}
