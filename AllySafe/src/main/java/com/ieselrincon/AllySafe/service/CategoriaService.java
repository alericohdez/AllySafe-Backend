package com.ieselrincon.AllySafe.service;

import com.ieselrincon.AllySafe.model.Categoria;
import com.ieselrincon.AllySafe.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaService {
    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public List<Categoria> obtenerTodos(){
        return categoriaRepository.findAll();
    }

    public Optional<Categoria> obtenerPorId(Integer id){
        return categoriaRepository.findById(id);
    }

    public Categoria guardar(Categoria categoria){
        return categoriaRepository.save(categoria);
    }

    public void eliminar(Integer id){
        categoriaRepository.deleteById(id);
    }
}
