package com.exemplo.meuprojeto.repository;

import com.exemplo.meuprojeto.model.Aresta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ArestaRepository extends JpaRepository<Aresta, Long> {
}