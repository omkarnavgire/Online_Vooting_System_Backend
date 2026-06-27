//package mypackage.model;
//
//import jakarta.persistence.*;
//import java.time.LocalDate;
//
//@Entity
//@Table(name = "election")
//public class Election {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Integer id;
//
//    private String title;
//
//    private LocalDate startDate;
//    private LocalDate endDate;
//
//    private String status; // ACTIVE / INACTIVE
//
//    public Election() {}
//
//    public Election(Integer id, String title, LocalDate startDate, LocalDate endDate, String status) {
//        this.id = id;
//        this.title = title;
//        this.startDate = startDate;
//        this.endDate = endDate;
//        this.status = status;
//    }
//
//    public Integer getId() {
//        return id;
//    }
//
//    public void setId(Integer id) {
//        this.id = id;
//    }
//
//    public String getTitle() {
//        return title;
//    }
//
//    public void setTitle(String title) {
//        this.title = title;
//    }
//
//    public LocalDate getStartDate() {
//        return startDate;
//    }
//
//    public void setStartDate(LocalDate startDate) {
//        this.startDate = startDate;
//    }
//
//    public LocalDate getEndDate() {
//        return endDate;
//    }
//
//    public void setEndDate(LocalDate endDate) {
//        this.endDate = endDate;
//    }
//
//    public String getStatus() {
//        return status;
//    }
//
//    public void setStatus(String status) {
//        this.status = status;
//    }
//}


package mypackage.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "election")
public class Election {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Integer id;

private String title;

private LocalDate startDate;

private LocalDate endDate;

private String status;

private boolean resultPublished = false;

public Election() {
}

public Election(
        Integer id,
        String title,
        LocalDate startDate,
        LocalDate endDate,
        String status,
        boolean resultPublished) {

    this.id = id;
    this.title = title;
    this.startDate = startDate;
    this.endDate = endDate;
    this.status = status;
    this.resultPublished = resultPublished;
}

public Integer getId() {
    return id;
}

public void setId(Integer id) {
    this.id = id;
}

public String getTitle() {
    return title;
}

public void setTitle(String title) {
    this.title = title;
}

public LocalDate getStartDate() {
    return startDate;
}

public void setStartDate(
        LocalDate startDate) {

    this.startDate = startDate;
}

public LocalDate getEndDate() {
    return endDate;
}

public void setEndDate(
        LocalDate endDate) {

    this.endDate = endDate;
}

public String getStatus() {
    return status;
}

public void setStatus(
        String status) {

    this.status = status;
}

public boolean isResultPublished() {
    return resultPublished;
}

public void setResultPublished(
        boolean resultPublished) {

    this.resultPublished = resultPublished;
}


}
