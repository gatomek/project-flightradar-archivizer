package pl.gatomek.flightradar.eventsaver.adapter.out.log.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pl.gatomek.flightradar.eventsaver.adapter.out.log.model.LogEntity;

import java.time.Instant;
import java.util.Optional;

@Repository
public interface LogRepository extends JpaRepository<LogEntity, Long> {
    Optional<LogEntity> findFirstByIcaoAndTimestamp(String icao, Instant timestamp);
}
