package com.appdev.furluv.sallehg3.service;

import com.appdev.furluv.sallehg3.model.BreederProfile;
import com.appdev.furluv.sallehg3.repository.BreederRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BreederService {

    private final BreederRepository breederRepository;

    public BreederService(BreederRepository breederRepository) {
        this.breederRepository = breederRepository;
    }

    public List<BreederProfile> getAllBreeders() {
        return breederRepository.findAll();
    }

    public Optional<BreederProfile> getBreederById(Long id) {
        return breederRepository.findById(id);
    }

    public BreederProfile saveBreeder(BreederProfile breeder) {
        return breederRepository.save(breeder);
    }

    public BreederProfile updateBreeder(Long id, BreederProfile updatedBreeder) {
        return breederRepository.findById(id)
                .map(breeder -> {
                    breeder.setKennelName(updatedBreeder.getKennelName());
                    breeder.setLocation(updatedBreeder.getLocation());
                    breeder.setDocuments(updatedBreeder.getDocuments());
                    return breederRepository.save(breeder);
                })
                .orElseGet(() -> {
                    updatedBreeder.setBreederID(id);
                    return breederRepository.save(updatedBreeder);
                });
    }

    public void deleteBreeder(Long id) {
        breederRepository.deleteById(id);
    }
}
