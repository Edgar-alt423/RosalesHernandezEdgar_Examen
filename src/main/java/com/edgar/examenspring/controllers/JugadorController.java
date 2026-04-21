package com.edgar.examenspring.controllers;

import com.edgar.examenspring.Dto.Jugador.BeanJugador;
import com.edgar.examenspring.Dto.Jugador.JugadorDTO;
import com.edgar.examenspring.Service.JugadorService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/jugadores")
public class JugadorController {

    private final JugadorService jugadorService;

    public JugadorController(JugadorService jugadorService) {
        this.jugadorService = jugadorService;
    }

    @PostMapping
    public BeanJugador crearJugador(@RequestBody JugadorDTO dto) {
        return jugadorService.crearJugador(dto);
    }

    @PutMapping("/{id}/recargar")
    public BeanJugador recargarSaldo(@PathVariable Long id,
                                     @RequestParam double monto) {
        return jugadorService.recargarSaldo(id, monto);
    }
}