package com.gabrielcastro.agendadortarefas.business;

import com.gabrielcastro.agendadortarefas.business.dto.TarefasDTO;
import com.gabrielcastro.agendadortarefas.business.mapper.TarefasConverter;
import com.gabrielcastro.agendadortarefas.infrastructure.entity.TarefasEntity;
import com.gabrielcastro.agendadortarefas.infrastructure.enums.StatusNotificacao;
import com.gabrielcastro.agendadortarefas.infrastructure.repository.TarefasRepository;
import com.gabrielcastro.agendadortarefas.infrastructure.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TarefasService {

  private final TarefasRepository tarefasRepository;
  private final TarefasConverter tarefaConverter;
  private final JwtUtil jwtUtil;


  public TarefasDTO gravarTarefa(String token, TarefasDTO dto) {
    String email = jwtUtil.extrairEmailToken(token.substring(7));

    dto.setDataCriacao(LocalDateTime.now());
    dto.setStatusNotificacao(StatusNotificacao.PENDENTE);
    dto.setEmailUsuario(email);

    TarefasEntity entity = tarefaConverter.paraTarefaEntity(dto);
    return tarefaConverter.paraTarefaDTO(tarefasRepository.save(entity));
  }
}
