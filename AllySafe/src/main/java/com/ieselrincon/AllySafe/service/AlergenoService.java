package com.ieselrincon.AllySafe.service;

import com.ieselrincon.AllySafe.model.Alergeno;
import com.ieselrincon.AllySafe.repository.AlergenoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlergenoService {
    public final AlergenoRepository alergenoRepository;

    public AlergenoService(AlergenoRepository alergenoRepository) {
        this.alergenoRepository = alergenoRepository;
    }

    public List<Alergeno> obtenerTodos(){
        return alergenoRepository.findAll();
    }
}
