package com.edgar.examenspring.Dto.Jugador;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "jugador")
public class BeanJugador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private double saldo;
    private boolean activo;
}



