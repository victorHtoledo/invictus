package com.invictus.api.repository;

import com.invictus.api.model.Consulta;
import com.invictus.api.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ConsultaRepository extends JpaRepository<Consulta, Long> {
    
    List<Consulta> findByUsuarioOrderByDataConsultaDesc(Usuario usuario);
    
}