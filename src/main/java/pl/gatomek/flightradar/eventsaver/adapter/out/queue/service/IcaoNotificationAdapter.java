package pl.gatomek.flightradar.eventsaver.adapter.out.queue.service;

import lombok.RequiredArgsConstructor;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import pl.gatomek.flightradar.eventsaver.application.port.out.IcaoNotificationPort;

import java.util.List;
import java.util.StringJoiner;

@RequiredArgsConstructor
@Service
public class IcaoNotificationAdapter implements IcaoNotificationPort {
    private final RabbitTemplate rabbitTemplate;
    private final Queue queue;

    @Override
    public void notify(List<String> savedLogs) {
        StringJoiner sj = new StringJoiner(",");
        savedLogs.forEach(sj::add);
        String notification = sj.toString();
        rabbitTemplate.convertAndSend(queue.getName(), notification);
    }
}
