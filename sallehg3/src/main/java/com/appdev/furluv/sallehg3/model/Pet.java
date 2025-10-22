package com.appdev.furluv.sallehg3.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tblPet_listing")
public class Pet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long listing_id;

    private String pet_name;
    private String breed;
    private int age;
    private String status;

    @ManyToOne
    @JoinColumn(name = "breederID")
    private BreederProfile breeder;

    public Pet() {}

    public Pet(String pet_name, String breed, int age, String status, BreederProfile breeder) {
        this.pet_name = pet_name;
        this.breed = breed;
        this.age = age;
        this.status = status;
        this.breeder = breeder;
    }

    public Long getListing_id() {
        return listing_id;
    }

    public void setListing_id(Long listing_id) {
        this.listing_id = listing_id;
    }

    public String getPet_name() {
        return pet_name;
    }

    public void setPet_name(String pet_name) {
        this.pet_name = pet_name;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public BreederProfile getBreeder() {
        return breeder;
    }

    public void setBreeder(BreederProfile breeder) {
        this.breeder = breeder;
    }
}
