package com.cademia.academiaAPI.service;

import com.cademia.academiaAPI.repository.TreinoRepository;
import org.springframework.stereotype.Service;

@Service
public class TreinoService {

    private  final TreinoRepository repository;

    public TreinoService(TreinoRepository repository) {
        this.repository = repository;
    }


}
