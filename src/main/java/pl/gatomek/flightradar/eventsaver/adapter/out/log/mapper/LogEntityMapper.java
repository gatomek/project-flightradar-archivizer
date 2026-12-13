package pl.gatomek.flightradar.eventsaver.adapter.out.log.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import pl.gatomek.flightradar.eventsaver.adapter.out.log.model.LogEntity;
import pl.gatomek.flightradar.eventsaver.application.domain.model.Log;

@Mapper
public interface LogEntityMapper {

    LogEntityMapper INSTANCE = Mappers.getMapper(LogEntityMapper.class);

    LogEntity toEntity(Log log);
}
