package com.gabrielcastro.agendadortarefas.business.mapper;

import com.gabrielcastro.agendadortarefas.business.dto.TarefasDTO;
import com.gabrielcastro.agendadortarefas.infrastructure.entity.TarefasEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TarefasConverter {

  TarefasEntity paraTarefaEntity(TarefasDTO dto);

  TarefasDTO paraTarefaDTO(TarefasEntity entity);
}
