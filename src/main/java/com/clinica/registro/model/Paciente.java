package com.clinica.registro.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Table(name="tb_paciente")
@Data
public class Paciente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_paciente")
    private Long idPaciente;

    private String nombres;

    @Column(name="apellido_paterno")
    private String apellidoPaterno;

    @Column(name="apellido_materno")
    private String apellidoMaterno;

    private String dni;

    @Column(name="fecha_nacimiento")
    private Date fechaNacimiento;

    private String telefono;

    private Integer estado;

    private Double imc;

    @Column(name="id_especialidad")
    private Long idEspecialidad;

    @Column(name="id_estado_civil")
    private Long idEstadoCivil;

    @Column(name="id_genero")
    private Long idGenero;
}