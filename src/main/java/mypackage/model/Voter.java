package mypackage.model;

import jakarta.persistence.*;

@Entity
@Table(name = "voters")
public class Voter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(unique = true, nullable = false)
    private String voterIdNumber;

    private boolean verified;

    private boolean hasVoted = false;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private UserAdmin user;

    public Voter() {}
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getVoterIdNumber() { 
    	return voterIdNumber; 
    	}
    public void setVoterIdNumber(String voterIdNumber) 
    { this.voterIdNumber = voterIdNumber; }

    public boolean isVerified() { return verified; }
    public void setVerified(boolean verified) { this.verified = verified; }

    public boolean isHasVoted() { return hasVoted; }
    public void setHasVoted(boolean hasVoted) { this.hasVoted = hasVoted; }

    public UserAdmin getUser() { return user; }
    public void setUser(UserAdmin user) { this.user = user; }
}