package com.gabrielcastro.agendadortarefas.controller;

import com.gabrielcastro.agendadortarefas.business.TarefasService;
import com.gabrielcastro.agendadortarefas.business.dto.TarefasDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tarefas")
@RequiredArgsConstructor
public class TarefasController {

  private final TarefasService tarefasService;


  @PostMapping
  public ResponseEntity<TarefasDTO> salvar(@RequestBody TarefasDTO dto,
                                           @RequestHeader("Authorization") String token) {
    return ResponseEntity.ok(tarefasService.gravarTarefa(token, dto));
  }
}
