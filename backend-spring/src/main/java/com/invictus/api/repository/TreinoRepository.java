package com.invictus.api.repository;

import com.invictus.api.model.Treino;
import com.invictus.api.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TreinoRepository extends JpaRepository<Treino, Long> {
    
    List<Treino> findByUsuarioAndAtivoTrueOrderByDataCriacaoDesc(Usuario usuario);
    
}