package com.ieselrincon.AllySafe.repository;

import com.ieselrincon.AllySafe.model.Alimento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AlimentoRepository extends JpaRepository<Alimento, Integer> {
    List<Alimento> findByUsuarioIdUsuario(Integer idUsuario);
    List<Alimento> findByCategoriaIdCategoria(Integer idCategoria);
}
