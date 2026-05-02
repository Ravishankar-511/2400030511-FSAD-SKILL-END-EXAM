package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.repository.TransportRepository;

@Service
public class TransportService 
{
    @Autowired
    TransportRepository repo;

    public Transport add(Transport t) 
    {
        return repo.save(t);
    }

    public String delete(int id)
    {
        if(repo.existsById(id))
        {
            repo.deleteById(id);
            return "Deleted";
        }
        else
        {
            return "ID Not Found";
        }
    }
    

}