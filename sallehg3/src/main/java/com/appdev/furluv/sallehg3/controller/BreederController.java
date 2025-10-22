package com.appdev.furluv.sallehg3.controller;

import com.appdev.furluv.sallehg3.model.BreederProfile;
import com.appdev.furluv.sallehg3.service.BreederService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/breeders")
@CrossOrigin(origins = "*")
public class BreederController {

    private final BreederService breederService;

    public BreederController(BreederService breederService) {
        this.breederService = breederService;
    }

    @GetMapping
    public List<BreederProfile> getAllBreeders() {
        return breederService.getAllBreeders();
    }

    @GetMapping("/{id}")
    public Optional<BreederProfile> getBreederById(@PathVariable Long id) {
        return breederService.getBreederById(id);
    }

    @PostMapping
    public BreederProfile createBreeder(@RequestBody BreederProfile breeder) {
        return breederService.saveBreeder(breeder);
    }

    @PutMapping("/{id}")
    public BreederProfile updateBreeder(@PathVariable Long id, @RequestBody BreederProfile breeder) {
        return breederService.updateBreeder(id, breeder);
    }

    @DeleteMapping("/{id}")
    public void deleteBreeder(@PathVariable Long id) {
        breederService.deleteBreeder(id);
    }
}
