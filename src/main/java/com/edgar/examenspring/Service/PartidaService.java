package com.edgar.examenspring.Service;

import com.edgar.examenspring.Dto.Partida.BeanPartida;
import com.edgar.examenspring.Dto.Partida.BeanPartida.EstadoPartida;
import com.edgar.examenspring.Dto.Jugador.BeanJugador;
import com.edgar.examenspring.Dto.Tiro.BeanTiro;
import com.edgar.examenspring.Repository.JugadorRepository;
import com.edgar.examenspring.Repository.PartidaRepository;
import com.edgar.examenspring.Repository.TiroRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
public class PartidaService {

    private final PartidaRepository partidaRepository;
    private final JugadorRepository jugadorRepository;
    private final TiroRepository tiroRepository;

    public PartidaService(PartidaRepository partidaRepository,
                          JugadorRepository jugadorRepository,
                          TiroRepository tiroRepository) {
        this.partidaRepository = partidaRepository;
        this.jugadorRepository = jugadorRepository;
        this.tiroRepository = tiroRepository;
    }

    public BeanPartida iniciarPartida(Long jugadorId, double apuesta) {
        BeanJugador jugador = jugadorRepository.findById(jugadorId)
                .orElseThrow(() -> new RuntimeException("Jugador no encontrado"));

        if (!jugador.isActivo())
            throw new RuntimeException("El jugador no está activo");

        if (jugador.getSaldo() < apuesta)
            throw new RuntimeException("Saldo insuficiente");

        jugador.setSaldo(jugador.getSaldo() - apuesta);
        jugadorRepository.save(jugador);

        BeanPartida partida = new BeanPartida();
        partida.setJugador(jugador);
        partida.setApuesta(apuesta);
        partida.setFecha(LocalDateTime.now());
        partida.setEstado(EstadoPartida.EN_JUEGO);

        return partidaRepository.save(partida);
    }

    public BeanTiro realizarTiro(Long partidaId) {
        BeanPartida partida = partidaRepository.findById(partidaId)
                .orElseThrow(() -> new RuntimeException("Partida no encontrada"));

        Random random = new Random();
        int dado1 = random.nextInt(6) + 1;
        int dado2 = random.nextInt(6) + 1;
        int suma = dado1 + dado2;

        BeanTiro tiro = new BeanTiro();
        tiro.setPartida(partida);
        tiro.setValorDado1(dado1);
        tiro.setValorDado2(dado2);
        tiro.setSuma(suma);

        if (suma == 7 || suma == 11) {
            tiro.setEsGanador(true);
            partida.setEstado(EstadoPartida.FINALIZADA);
            BeanJugador jugador = partida.getJugador();
            jugador.setSaldo(jugador.getSaldo() + (partida.getApuesta() * 2));
            jugadorRepository.save(jugador);

        } else if (suma == 2 || suma == 3 || suma == 12) {
            tiro.setEsGanador(false);
            partida.setEstado(EstadoPartida.FINALIZADA);

        } else {
            tiro.setEsGanador(false);
        }

        partidaRepository.save(partida);
        return tiroRepository.save(tiro);
    }

    public BeanPartida finalizarPartidaManual(Long partidaId) {
        BeanPartida partida = partidaRepository.findById(partidaId)
                .orElseThrow(() -> new RuntimeException("Partida no encontrada"));
        partida.setEstado(EstadoPartida.FINALIZADA);
        return partidaRepository.save(partida);
    }


    public List<BeanPartida> obtenerHistorialPartidas(Long jugadorId) {
        return partidaRepository.findByJugadorId(jugadorId);
    }
}