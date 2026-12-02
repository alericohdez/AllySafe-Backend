package com.ieselrincon.AllySafe.service;

import com.ieselrincon.AllySafe.model.AlimentoAlergeno;
import com.ieselrincon.AllySafe.repository.AlimentoAlergenoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlimentoAlergenoService {

    private final AlimentoAlergenoRepository alimentoAlergenoRepository;

    public AlimentoAlergenoService(AlimentoAlergenoRepository alimentoAlergenoRepository) {
        this.alimentoAlergenoRepository = alimentoAlergenoRepository;
    }

    public List<AlimentoAlergeno> obtenerTodos() {
        return alimentoAlergenoRepository.findAll();
    }

    public Optional<AlimentoAlergeno> obtenerPorId(Integer id) {
        return alimentoAlergenoRepository.findById(id);
    }

    public List<AlimentoAlergeno> obtenerPorAlimento(Integer idAlimento) {
        return alimentoAlergenoRepository.findByAlimentoIdAlimento(idAlimento);
    }

    public AlimentoAlergeno guardar(AlimentoAlergeno alimentoAlergeno) {
        return alimentoAlergenoRepository.save(alimentoAlergeno);
    }

    public void eliminar(Integer id) {
        alimentoAlergenoRepository.deleteById(id);
    }
}