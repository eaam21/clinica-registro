package com.clinica.registro.service;

import com.clinica.registro.configuration.MQConfig;
import com.clinica.registro.model.PacienteDTO;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class Consumidor {
    @RabbitListener(queues = MQConfig.QUEUE)
    public void receive(PacienteDTO paciente) {
        System.out.println("EL MENSAJE DE LA COLA ES: " + paciente);
    }
}
