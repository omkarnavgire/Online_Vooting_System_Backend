package mypackage.model;

import jakarta.persistence.*;

@Entity
@Table(name = "candidate")
public class Candidate {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String party;
    private String symbol;
    private String photo;

    @Column(nullable = false)
    private Integer voteCount = 0;  

    @ManyToOne
    @JoinColumn(name = "election_id")
    private Election election;

    public Candidate() {
    }

    public Candidate(int id, String name, String party, String symbol,
                     String photo, Integer voteCount, Election election) {
        this.id = id;
        this.name = name;
        this.party = party;
        this.symbol = symbol;
        this.photo = photo;
        this.voteCount = voteCount;
        this.election = election;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getParty() {
        return party;
    }

    public void setParty(String party) {
        this.party = party;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public Integer getVoteCount() {
        return voteCount;
    }

    public void setVoteCount(Integer voteCount) {
        this.voteCount = voteCount;
    }

    public Election getElection() {
        return election;
    }

    public void setElection(Election election) {
        this.election = election;
    }
}
