package com.edgar.examenspring.Service;

import com.edgar.examenspring.Dto.Jugador.BeanJugador;
import com.edgar.examenspring.Dto.Jugador.JugadorDTO;
import com.edgar.examenspring.Repository.JugadorRepository;
import org.springframework.stereotype.Service;

@Service
public class JugadorService {

    private final JugadorRepository jugadorRepository;

    public JugadorService(JugadorRepository jugadorRepository) {
        this.jugadorRepository = jugadorRepository;
    }

    public BeanJugador crearJugador(JugadorDTO dto) {
        BeanJugador jugador = new BeanJugador();
        jugador.setNombre(dto.getNombre());
        jugador.setSaldo(dto.getSaldo());
        jugador.setActivo(dto.getActivo());
        return jugadorRepository.save(jugador);
    }

    public BeanJugador recargarSaldo(Long jugadorId, double monto) {
        BeanJugador jugador = jugadorRepository.findById(jugadorId)
                .orElseThrow(() -> new RuntimeException("Jugador no encontrado"));
        jugador.setSaldo(jugador.getSaldo() + monto);
        return jugadorRepository.save(jugador);
    }
}
