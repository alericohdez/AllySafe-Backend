package com.ieselrincon.AllySafe.controller;

import com.ieselrincon.AllySafe.model.Categoria;
import com.ieselrincon.AllySafe.service.CategoriaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categoria")
@CrossOrigin(origins = "*")
public class CategoriaController {
    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping("/listar")
    public ResponseEntity<List<Categoria>> listar(){
        return ResponseEntity.ok(categoriaService.obtenerTodos());
    }
}
