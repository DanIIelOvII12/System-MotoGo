package com.mycompany.motogo.service.mapper;

import com.mycompany.motogo.domain.MarcaMoto;
import com.mycompany.motogo.service.dto.MarcaMotoDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link MarcaMoto} and its DTO {@link MarcaMotoDTO}.
 */
@Mapper(componentModel = "spring")
public interface MarcaMotoMapper extends EntityMapper<MarcaMotoDTO, MarcaMoto> {}
