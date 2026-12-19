package pl.gatomek.flightradar.eventsaver.application.port.out;

import java.util.List;

public interface IcaoNotificationPort {
    void notify(List<String> savedLogs);
}
