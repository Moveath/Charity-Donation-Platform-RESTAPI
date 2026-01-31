package com.example.charity.controller;
import com.example.charity.model.Donor;
import com.example.charity.repository.DonorRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/donors")
public class DonorController
{
    private final DonorRepository donorRepository;
    public DonorController(DonorRepository donorRepository)
    {
        this.donorRepository = donorRepository;
    }
    // http://localhost:8080/api/donors
    @GetMapping
    public List<Donor> getAllDonors()
    {
        return donorRepository.findAll();
    }
    // http://localhost:8080/api/donors
    @PostMapping
    public Donor createDonor(@RequestBody Donor donor)
    {
        return donorRepository.save(donor);
    }
}
