package foodflow.infrastructure.output.persistence.mongodb.macros;

import foodflow.domain.dtos.macros.MacrosDto;
import foodflow.domain.model.Macros;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MacrosMapper {

Macros toEntity (MacrosDto macrosDto);

}
