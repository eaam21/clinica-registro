package com.clinica.registro.service;

import com.clinica.registro.constants.Constantes;
import com.clinica.registro.model.Paciente;
import com.clinica.registro.model.dto.PacienteDTO;
import com.clinica.registro.repository.PacienteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Log4j2
public class Consumidor {

    private final PacienteRepository pacienteRepository;
    private static final Integer ESTADO_ACTIVO = 1;

    @KafkaListener(topics = Constantes.TOPICO, groupId = "paciente-group")
    public void receiveRegistrar(PacienteDTO pacienteDTO) {
        System.out.println("EL MENSAJE DEL TOPICO ES: " + pacienteDTO);
        try {
            Paciente nuevoPaciente = new Paciente();
            nuevoPaciente.setNombres(pacienteDTO.personaDTO().nombres());
            nuevoPaciente.setApellidoPaterno(pacienteDTO.personaDTO().apellidoPaterno());
            nuevoPaciente.setApellidoMaterno(pacienteDTO.personaDTO().apellidoMaterno());
            nuevoPaciente.setDni(pacienteDTO.personaDTO().dni());
            nuevoPaciente.setFechaNacimiento(pacienteDTO.personaDTO().fechaNacimiento());
            nuevoPaciente.setTelefono(pacienteDTO.personaDTO().telefono());
            nuevoPaciente.setEstado(ESTADO_ACTIVO);
            nuevoPaciente.setImc(pacienteDTO.imc());
            nuevoPaciente.setIdEspecialidad(pacienteDTO.idEspecialidad());
            nuevoPaciente.setIdEstadoCivil(pacienteDTO.personaDTO().estadoCivil().idEstadoCivil());
            nuevoPaciente.setIdGenero(pacienteDTO.personaDTO().genero().idGenero());
            pacienteRepository.save(nuevoPaciente);
        } catch (Exception e) {
            log.error(e.getMessage());
        }
    }
}
