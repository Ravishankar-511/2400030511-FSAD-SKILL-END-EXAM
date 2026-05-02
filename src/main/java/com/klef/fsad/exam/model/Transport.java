package com.klef.fsad.exam.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Transport 
{
    @Id
    public int id;     // manual ID (not null)

    public String name;
    public String date;
    public String status;
}