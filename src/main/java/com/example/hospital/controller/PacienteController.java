package com.example.hospital.controller;

import com.example.hospital.model.Paciente;
import com.example.hospital.service.PacienteService;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// La clase controller esta siendo realizado individualmente sin ayuda, ni conocimientos previos. Por ende
// es posible que tenga errores, o que no siga las mejores practicas. Sin embargo, se esta realizando con el objetivo
// de aprender, practicar y entender todo, ya que, es nuevo para mi, no busco crear una aplicación perfecta.

@RestController
@RequestMapping("/api/v0/hospital")
public class PacienteController {

    @Autowired
    private PacienteService pacienteService;

    @GetMapping
    public List<Paciente> findAll(){
        return pacienteService.findAll();
    }

    @GetMapping("{id}")
    public Paciente getPatientById(@PathVariable int id){
        return pacienteService.getPatientById(id);
    }

    @PostMapping
    public Paciente savePatient(@RequestBody Paciente libro){
        return pacienteService.savePatient(libro);
    }

    @PutMapping("{id}")
    public Paciente updatePatient(@PathVariable int id, @RequestBody Paciente libro){
        return pacienteService.updatePatient(libro);
    }

    @DeleteMapping("{id}")
    public String deletePatient(@PathVariable int id){
        return pacienteService.deletePatient(id);
    }

}
