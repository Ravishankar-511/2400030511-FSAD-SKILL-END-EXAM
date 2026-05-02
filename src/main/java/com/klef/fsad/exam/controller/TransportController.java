package com.klef.fsad.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.service.TransportService;

@RestController
@RequestMapping("/transport")
public class TransportController 
{
    @Autowired
    TransportService service;

    @PostMapping
    public Transport add(@RequestBody Transport t) 
    {
        return service.add(t);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) 
    {
        return service.delete(id);
    }
}