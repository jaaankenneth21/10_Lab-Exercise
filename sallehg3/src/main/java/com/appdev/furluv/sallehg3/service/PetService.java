package com.appdev.furluv.sallehg3.service;

import com.appdev.furluv.sallehg3.model.Pet;
import com.appdev.furluv.sallehg3.repository.PetRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PetService {

    private final PetRepository petRepository;

    public PetService(PetRepository petRepository) {
        this.petRepository = petRepository;
    }

    public List<Pet> getAllPets() {
        return petRepository.findAll();
    }

    public Optional<Pet> getPetById(Long id) {
        return petRepository.findById(id);
    }

    public Pet savePet(Pet pet) {
        return petRepository.save(pet);
    }

    public Pet updatePet(Long id, Pet updatedPet) {
        return petRepository.findById(id)
                .map(pet -> {
                    pet.setPet_name(updatedPet.getPet_name());
                    pet.setBreed(updatedPet.getBreed());
                    pet.setAge(updatedPet.getAge());
                    pet.setStatus(updatedPet.getStatus());
                    pet.setBreeder(updatedPet.getBreeder());
                    return petRepository.save(pet);
                })
                .orElseGet(() -> {
                    updatedPet.setListing_id(id);
                    return petRepository.save(updatedPet);
                });
    }

    public void deletePet(Long id) {
        petRepository.deleteById(id);
    }
}
