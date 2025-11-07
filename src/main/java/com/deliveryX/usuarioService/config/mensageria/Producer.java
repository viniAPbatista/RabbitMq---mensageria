package com.deliveryX.usuarioService.config.mensageria;

import lombok.RequiredArgsConstructor;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class Producer {

    private final RabbitTemplate rabbitTemplate;

    @Value("${app.queue.main}")
    private String queue;

    public void sendMessage(final NovoUsuarioPayload message) {
        try {
            rabbitTemplate.convertAndSend(queue, message);
        } catch (AmqpException exception) {
            throw new RuntimeException("Erro ao enviar mensagem!", exception);
        }
    }
}
