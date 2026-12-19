package pl.gatomek.flightradar.eventsaver.application.domain.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import pl.gatomek.flightradar.eventsaver.application.domain.model.Log;
import pl.gatomek.flightradar.eventsaver.application.port.in.SaveLogUseCase;
import pl.gatomek.flightradar.eventsaver.application.port.out.IcaoNotificationPort;
import pl.gatomek.flightradar.eventsaver.application.port.out.PersistEventPort;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Slf4j
@RequiredArgsConstructor
@Service
public class SaveLogService implements SaveLogUseCase {
    private final PersistEventPort persistEventPort;
    private final IcaoNotificationPort icaoNotificationPort;

    @Override
    public void saveLogs(List<Log> aLogs) {
        Set<String> savedLogs = HashSet.newHashSet(aLogs.size());

        for (Log aLog : aLogs) {
            try {
                if (persistEventPort.persistSingleLog(aLog)) {
                    savedLogs.add( aLog.getIcao());
                }
            } catch (DataIntegrityViolationException ex) {
                log.warn("Data Integrity Violation", ex);
            } catch (Exception ex) {
                log.warn("General Exception", ex);
            }
        }

        icaoNotificationPort.notify(savedLogs.stream().toList());
    }
}
