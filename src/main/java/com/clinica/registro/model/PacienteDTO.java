package com.clinica.registro.model;

public record PacienteDTO(
        PersonaDTO personaDTO,
        Double imc
) {
}
