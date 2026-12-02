package com.ieselrincon.AllySafe.repository;

import com.ieselrincon.AllySafe.model.AlimentoAlergeno;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AlimentoAlergenoRepository extends JpaRepository<AlimentoAlergeno, Integer> {
    List<AlimentoAlergeno> findByAlimentoIdAlimento(Integer idAlimento);
    List<AlimentoAlergeno> findByAlergenoIdAlergeno(Integer idAlergeno);
}