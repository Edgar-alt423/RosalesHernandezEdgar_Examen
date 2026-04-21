package com.edgar.examenspring.Dto.Tiro;

import com.edgar.examenspring.Dto.Partida.BeanPartida;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.context.annotation.Bean;

@Data
@Entity
@Table(name = "tiro")
public class BeanTiro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "partida_id")
    private BeanPartida partida;

    private double valorDado1;
    private double valorDado2;
    private double suma;

    private boolean esGanador;
}