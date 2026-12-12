package pl.gatomek.flightradar.eventsaver.application.port.in;

import pl.gatomek.flightradar.eventsaver.application.domain.model.Log;

import java.util.List;

public interface SaveLogUseCase {
    void saveLogs(List<Log> logs);
}
