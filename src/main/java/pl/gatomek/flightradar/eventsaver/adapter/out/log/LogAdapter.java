package pl.gatomek.flightradar.eventsaver.adapter.out.log;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import pl.gatomek.flightradar.eventsaver.adapter.out.log.mapper.LogEntityMapper;
import pl.gatomek.flightradar.eventsaver.adapter.out.log.model.LogEntity;
import pl.gatomek.flightradar.eventsaver.adapter.out.log.repo.LogRepository;
import pl.gatomek.flightradar.eventsaver.application.domain.model.Log;
import pl.gatomek.flightradar.eventsaver.application.port.out.PersistEventPort;

@RequiredArgsConstructor
@Component
public class LogAdapter implements PersistEventPort {

    private final LogRepository aircraftLogRepository;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public boolean persistSingleLog(Log log) {
        LogEntity found = aircraftLogRepository.findLogByIcaoAndTimestamp(log.getIcao(), log.getTimestamp());
        if (found != null) {
            return false;
        }

        LogEntity logEntity = LogEntityMapper.INSTANCE.toEntity(log);
        aircraftLogRepository.saveAndFlush(logEntity);
        return true;
    }
}
