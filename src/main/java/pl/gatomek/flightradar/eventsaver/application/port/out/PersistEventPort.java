package pl.gatomek.flightradar.eventsaver.application.port.out;

import pl.gatomek.flightradar.eventsaver.application.domain.model.Log;

public interface PersistEventPort {
    boolean persistSingleLog(Log log);
}
