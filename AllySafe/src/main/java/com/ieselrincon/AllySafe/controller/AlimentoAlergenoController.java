package com.ieselrincon.AllySafe.controller;

import com.ieselrincon.AllySafe.model.AlimentoAlergeno;
import com.ieselrincon.AllySafe.service.AlimentoAlergenoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alimento-alergeno")
@CrossOrigin(origins = "*")
public class AlimentoAlergenoController {

    private final AlimentoAlergenoService alimentoAlergenoService;

    public AlimentoAlergenoController(AlimentoAlergenoService alimentoAlergenoService) {
        this.alimentoAlergenoService = alimentoAlergenoService;
    }

    @GetMapping("/listar")
    public ResponseEntity<List<AlimentoAlergeno>> listar() {
        return ResponseEntity.ok(alimentoAlergenoService.obtenerTodos());
    }

    @GetMapping("/alimento/{idAlimento}")
    public ResponseEntity<List<AlimentoAlergeno>> listarPorAlimento(@PathVariable Integer idAlimento) {
        return ResponseEntity.ok(alimentoAlergenoService.obtenerPorAlimento(idAlimento));
    }

    @PostMapping("/guardar")
    public ResponseEntity<AlimentoAlergeno> guardar(@Valid @RequestBody AlimentoAlergeno alimentoAlergeno) {
        AlimentoAlergeno nuevo = alimentoAlergenoService.guardar(alimentoAlergeno);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AlimentoAlergeno> actualizar(
            @PathVariable Integer id,
            @Valid @RequestBody AlimentoAlergeno alimentoAlergeno) {
        return alimentoAlergenoService.obtenerPorId(id)
                .map(existente -> {
                    alimentoAlergeno.setIdAlimentoAlergeno(id);
                    return ResponseEntity.ok(alimentoAlergenoService.guardar(alimentoAlergeno));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        if (alimentoAlergenoService.obtenerPorId(id).isPresent()) {
            alimentoAlergenoService.eliminar(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}