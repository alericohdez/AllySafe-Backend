package com.ieselrincon.AllySafe.service;

import com.ieselrincon.AllySafe.model.Categoria;
import com.ieselrincon.AllySafe.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {
    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public List<Categoria> obtenerTodos(){
        return categoriaRepository.findAll();
    }
}
