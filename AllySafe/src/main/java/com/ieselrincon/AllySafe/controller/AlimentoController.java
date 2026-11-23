package com.ieselrincon.AllySafe.controller;

import com.ieselrincon.AllySafe.model.Alimento;
import com.ieselrincon.AllySafe.service.AlimentoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alimento")
@CrossOrigin(origins = "*")

public class AlimentoController {
    private final AlimentoService alimentoService;

    public AlimentoController(AlimentoService alimentoService) {
        this.alimentoService = alimentoService;
    }

    @GetMapping("/listar")
    public ResponseEntity<List<Alimento>> listar() {
        return ResponseEntity.ok(alimentoService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Alimento> buscarPorId(@PathVariable Integer id) {
        return alimentoService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/guardar")
    public ResponseEntity<?> guardar(@Valid @RequestBody Alimento alimento) {
        Alimento nuevoAlimento = alimentoService.guardar(alimento);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoAlimento);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Alimento> actualizar(@PathVariable Integer id, @Valid @RequestBody Alimento alimento) {
        return alimentoService.obtenerPorId(id)
                .map(a -> {
                    alimento.setIdAlimento(id);
                    return ResponseEntity.ok(alimentoService.guardar(alimento));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        if (alimentoService.obtenerPorId(id).isPresent()) {
            alimentoService.eliminar(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

}