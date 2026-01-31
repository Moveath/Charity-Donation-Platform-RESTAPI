package com.example.charity.repository;
import com.example.charity.model.Donor;
import org.springframework.data.jpa.repository.JpaRepository;
public interface DonorRepository extends JpaRepository<Donor, Long>
{
}
