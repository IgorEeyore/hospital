package com.example.hospital.service;

import com.example.hospital.model.Paciente;
import com.example.hospital.repository.PacienteRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PacienteService {

    @Autowired
    private PacienteRepository pacienteRepository;

    public List<Paciente> findAll(){
        return pacienteRepository.findAll();
    }

    public Optional<Paciente> getPatientById(Integer id){
        return pacienteRepository.findById(id);
    }

    public Paciente getPatienteById2(int id){
        return pacienteRepository.findById(id).get();
    }

    public void delete(int id){
        pacienteRepository.deleteById(id);
    }
}
