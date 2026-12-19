package pl.gatomek.flightradar.eventsaver.adapter.out.queue.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitSenderConfig {
    static final String OUTPUT_QUEUE_NAME = "LOGGER_TO_ANALYZER";

    @Bean
    Queue queue() {
        return new Queue(OUTPUT_QUEUE_NAME, true);
    }
}
