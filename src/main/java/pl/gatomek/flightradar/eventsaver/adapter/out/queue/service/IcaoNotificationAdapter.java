package pl.gatomek.flightradar.eventsaver.adapter.out.queue.service;

import lombok.RequiredArgsConstructor;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import pl.gatomek.flightradar.eventsaver.application.port.out.IcaoNotificationPort;

import java.nio.charset.StandardCharsets;

@RequiredArgsConstructor
@Service
public class IcaoNotificationAdapter implements IcaoNotificationPort {
    private final RabbitTemplate rabbitTemplate;
    private final Queue queue;

    @Override
    public void notify(String icao) {
        byte[] body = icao.getBytes(StandardCharsets.UTF_8);
        rabbitTemplate.convertAndSend(queue.getName(), body);
    }
}
