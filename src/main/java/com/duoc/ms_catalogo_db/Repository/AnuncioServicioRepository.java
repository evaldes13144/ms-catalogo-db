package com.duoc.ms_catalogo_db.Repository;

import com.duoc.ms_catalogo_db.Model.Entity.AnuncioServicio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AnuncioServicioRepository extends JpaRepository<AnuncioServicio, Long> {
    List<AnuncioServicio> findByUbicacionCiudadAndEstado(String ciudad, String estado);
}