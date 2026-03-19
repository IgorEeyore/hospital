package com.example.hospital.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Data;

import java.util.Date;


@Entity
@Table(name="paciente")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Paciente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_paciente;

    @Column(name="rut", unique = true,length = 13, nullable = false)
    @NotBlank(message = "RUT es obligatorio")
    @Pattern(
        regexp = "^[0-9]{7,8}-[0-9Kk]$",
        message="El rut debe tener formato 12345678-9 ( Chile )"
    )
    private String rut;

    @Column(nullable = false)
    @NotBlank(message = "Los nombres son obligatorios")
    @Size(min=3,max=100,message="Los nombres deben tener entre 3 y 100 caracteres")
    private String nombres;

    @Column(nullable = false)
    @NotBlank(message = "Los apellidos son obligatorios")
    @Size(min=3,max=100,message="Los apellidos deben tener entre 3 y 100 caracteres")
    private String apellidos;

    @Column(nullable = true)
    @Past(message = "La fecha de nacimiento debe ser en el pasado")
    private Date fechaNacimiento;

    @Column(nullable = false , unique=true)
    @NotBlank(message = "El correo deb ser obligatorio")
    @Email(message = "El formato del correo no es valido")
    private String correo;
}
