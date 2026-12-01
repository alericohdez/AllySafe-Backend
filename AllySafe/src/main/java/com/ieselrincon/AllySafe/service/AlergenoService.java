package com.ieselrincon.AllySafe.service;

import com.ieselrincon.AllySafe.model.Alergeno;
import com.ieselrincon.AllySafe.repository.AlergenoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlergenoService {
    public final AlergenoRepository alergenoRepository;

    public AlergenoService(AlergenoRepository alergenoRepository) {
        this.alergenoRepository = alergenoRepository;
    }

    public List<Alergeno> obtenerTodos(){
        return alergenoRepository.findAll();
    }

    public Optional<Alergeno> obtenerPorId(Integer id){
        return alergenoRepository.findById(id);
    }

    public Alergeno guardar(Alergeno alergeno){
        return alergenoRepository.save(alergeno);
    }

    public void eliminar(Integer id){
        alergenoRepository.deleteById(id);
    }
}
