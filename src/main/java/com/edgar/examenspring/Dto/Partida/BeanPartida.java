package com.edgar.examenspring.Dto.Partida;

import com.edgar.examenspring.Dto.Jugador.BeanJugador;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "partida")
public class BeanPartida {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime fecha;

    @Enumerated(EnumType.STRING)
    private EstadoPartida estado;

    @ManyToOne
    @JoinColumn(name = "jugador_id")
    private BeanJugador jugador;

    private double apuesta;

    public enum EstadoPartida {
        CREADA, EN_JUEGO, FINALIZADA
    }
}
