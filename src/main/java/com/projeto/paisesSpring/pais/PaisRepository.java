package com.projeto.paisesSpring.pais;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PaisRepository extends JpaRepository<Pais,Long> {
    List<Pais> findAllByAtivoTrue();
}
