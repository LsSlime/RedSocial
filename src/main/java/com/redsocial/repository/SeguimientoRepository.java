package com.redsocial.repository;

import com.redsocial.model.Seguimiento;
import com.redsocial.model.SeguimientoId;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SeguimientoRepository extends JpaRepository<Seguimiento, SeguimientoId> {

    //A quien sigue un usuario
    List<Seguimiento> findBySeguidorId(Long seguidorId);

    //Quien sigue a un usuario
    List<Seguimiento> findBySeguidoId(Long seguidoId);

    boolean existsBySeguidorIdAndSeguidoId(Long seguidorId, Long seguidoId);
}
