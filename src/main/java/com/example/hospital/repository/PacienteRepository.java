package com.example.hospital.repository;

import com.example.hospital.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import org.springframework.stereotype.Repository;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Integer>{

    //No necesitas agregar ningun método . JPaRepository ya tiene findAll() y los demas implementados
    //No necesitas agregar findById ya que lo incluye
}
