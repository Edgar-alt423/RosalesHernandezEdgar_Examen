package com.edgar.examenspring.controllers;

import com.edgar.examenspring.Dto.Partida.BeanPartida;
import com.edgar.examenspring.Dto.Partida.PartidaDTO;
import com.edgar.examenspring.Dto.Tiro.BeanTiro;
import com.edgar.examenspring.Service.PartidaService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/partidas")
public class PartidaController {

    private final PartidaService partidaService;

    public PartidaController(PartidaService partidaService) {
        this.partidaService = partidaService;
    }

    @PostMapping("/iniciar")
    public BeanPartida iniciarPartida(@RequestBody PartidaDTO dto) {
        return partidaService.iniciarPartida(dto.getJugadorId(), dto.getApuesta());
    }

    @PostMapping("/{id}/tiro")
    public BeanTiro realizarTiro(@PathVariable Long id) {
        return partidaService.realizarTiro(id);
    }

    @PutMapping("/{id}/finalizar")
    public BeanPartida finalizarManual(@PathVariable Long id) {
        return partidaService.finalizarPartidaManual(id);
    }

    @GetMapping("/historial/{jugadorId}")
    public List<BeanPartida> historial(@PathVariable Long jugadorId) {
        return partidaService.obtenerHistorialPartidas(jugadorId);
    }
}
