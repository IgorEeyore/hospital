package com.example.hospital.service;

import com.example.hospital.model.Paciente;
import com.example.hospital.repository.PacienteRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class PacienteService {

    @Autowired
    private PacienteRepository pacienteRepository;

    public List<Paciente> findAll(){
        return pacienteRepository.findAll();
    }

    public Paciente getPatientById(int id){
        return pacienteRepository.findById(id).get();
    }

    public Paciente savePatient(Paciente paciente){
        return pacienteRepository.save(paciente);
    }

    public Paciente updatePatient(Paciente paciente){
        pacienteRepository.updatePatient(paciente.getId_paciente(), paciente.getRut(), paciente.getNombres(), paciente.getApellidos(), paciente.getFechaNacimiento().toString(), paciente.getCorreo());
        return paciente;
    }

    public String deletePatient(int id){
        pacienteRepository.deleteById(id);
        return "Paciente eliminado";
    }
}
