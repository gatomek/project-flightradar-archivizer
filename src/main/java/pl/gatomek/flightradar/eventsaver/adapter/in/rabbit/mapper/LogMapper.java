package pl.gatomek.flightradar.eventsaver.adapter.in.rabbit.mapper;

import org.mapstruct.AfterMapping;
import org.mapstruct.Context;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;
import pl.gatomek.flightradar.eventsaver.adapter.in.rabbit.model.AircraftLog;
import pl.gatomek.flightradar.eventsaver.application.domain.model.Log;

import java.time.Instant;

@Mapper
public interface LogMapper {
    LogMapper INSTANCE = Mappers.getMapper(LogMapper.class);

    Log toLog(AircraftLog log, @Context Instant timestamp);

    @AfterMapping
    default void applyTimestamp(@MappingTarget Log log, @Context Instant timestamp) {
        log.setTimestamp(timestamp);
    }
}
