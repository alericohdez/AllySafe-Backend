package com.ieselrincon.AllySafe.service;

import com.ieselrincon.AllySafe.model.Alimento;
import com.ieselrincon.AllySafe.repository.AlimentoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlimentoService {
    public final AlimentoRepository alimentoRepository;

    public AlimentoService(AlimentoRepository alimentoRepository) {
        this.alimentoRepository = alimentoRepository;
    }

    public List<Alimento> obtenerTodos(){
        return alimentoRepository.findAll();
    }

    public Optional<Alimento> obtenerPorId(Integer id){
        return alimentoRepository.findById(id);
    }

    public Alimento guardar(Alimento alimento){
        return alimentoRepository.save(alimento);
    }

    public void eliminar(Integer id){
        alimentoRepository.deleteById(id);
    }

    public List<Alimento> obtenerPorUsuario(Integer idUsuario) {
        return alimentoRepository.findByUsuarioIdUsuario(idUsuario);
    }

    public List<Alimento> obtenerPorCategoria(Integer idCategoria) {
        return alimentoRepository.findByCategoriaIdCategoria(idCategoria);
    }
}
