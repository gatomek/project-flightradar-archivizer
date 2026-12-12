package pl.gatomek.flightradar.eventsaver.application.domain.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import pl.gatomek.flightradar.eventsaver.application.domain.model.Log;
import pl.gatomek.flightradar.eventsaver.application.port.in.SaveLogUseCase;
import pl.gatomek.flightradar.eventsaver.application.port.out.IcaoNotificationPort;
import pl.gatomek.flightradar.eventsaver.application.port.out.PersistEventPort;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Service
public class SaveLogService implements SaveLogUseCase {
    private final PersistEventPort persistEventPort;
    private final IcaoNotificationPort icaoNotificationPort;

    @Override
    public void saveLogs(List<Log> aLogs) {
        for (Log aLog : aLogs) {
            try {
                if (persistEventPort.persistSingleLog(aLog)) {
                    icaoNotificationPort.notify(aLog.getIcao());
                }
            } catch (DataIntegrityViolationException ex) {
                log.warn("Data Integrity Violation", ex);
            } catch (Exception ex) {
                log.warn("General Exception", ex);
            }
        }
    }
}
