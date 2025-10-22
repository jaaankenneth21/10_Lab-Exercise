package com.appdev.furluv.sallehg3.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "tblBreederProfile")
public class BreederProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long breederID;

    private String kennelName;
    private String location;
    private String documents;

    @OneToMany(mappedBy = "breeder", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Pet> pets;

    public BreederProfile() {}

    public BreederProfile(String kennelName, String location, String documents) {
        this.kennelName = kennelName;
        this.location = location;
        this.documents = documents;
    }

    public Long getBreederID() {
        return breederID;
    }

    public void setBreederID(Long breederID) {
        this.breederID = breederID;
    }

    public String getKennelName() {
        return kennelName;
    }

    public void setKennelName(String kennelName) {
        this.kennelName = kennelName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDocuments() {
        return documents;
    }

    public void setDocuments(String documents) {
        this.documents = documents;
    }

    public List<Pet> getPets() {
        return pets;
    }

    public void setPets(List<Pet> pets) {
        this.pets = pets;
    }
}
