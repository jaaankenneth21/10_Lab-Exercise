package com.appdev.furluv.sallehg3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.appdev.furluv.sallehg3.model.Pet;

public interface PetRepository extends JpaRepository<Pet, Long> {
}
