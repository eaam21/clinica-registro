package com.clinica.registro.model.dto;

public record PacienteDTO(
        PersonaDTO personaDTO,
        Double peso,
        Double talla,
        Double imc,
        Long idEspecialidad
) {
}
