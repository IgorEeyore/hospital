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
    
    // Aca voy a agregar un método personalizado para actualizar un paciente, ya que JpaRepository no 
    // tiene un método específico para eso
    @Query("UPDATE Paciente p SET p.rut = :rut, p.nombres = :nombres, p.apellidos = :apellidos, p.fechaNacimiento = :fechaNacimiento, p.correo = :correo WHERE p.id_paciente = :id")
    public void updatePatient(@Param("id") int id, @Param("rut") String rut, @Param("nombres") String nombres, @Param("apellidos") String apellidos, @Param("fechaNacimiento") String fechaNacimiento, @Param("correo") String correo);
}
