package com.ieselrincon.AllySafe.controller;

import com.ieselrincon.AllySafe.model.Alergeno;
import com.ieselrincon.AllySafe.service.AlergenoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alergeno")
@CrossOrigin(origins = "*")
public class AlergenoController {
    private final AlergenoService alergenoService;

    public AlergenoController(AlergenoService alergenoService) {
        this.alergenoService = alergenoService;
    }

    @GetMapping("/listar")
    public ResponseEntity<List<Alergeno>> listar(){
        return ResponseEntity.ok(alergenoService.obtenerTodos());
    }
}
