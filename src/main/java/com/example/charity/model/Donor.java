package com.example.charity.model;
import jakarta.persistence.*;
@Entity
public class Donor
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Double amount;
    public Donor() {}
    public Long getId()
    {
        return id;
    }
    public String getName()
    {
        return name;
    }
    public Double getAmount()
    {
        return amount;
    }
    public void setName(String name)
    {
        this.name = name;
    }
    public void setAmount(Double amount)
    {
        this.amount = amount;
    }
}
