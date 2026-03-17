package com.cademia.academiaAPI.service;

import com.cademia.academiaAPI.repository.PlanoRepository;
import org.springframework.stereotype.Service;

@Service
public class PlanoService {

    private final PlanoRepository repository;

    public PlanoService(PlanoRepository repository) {
        this.repository = repository;
    }
}
