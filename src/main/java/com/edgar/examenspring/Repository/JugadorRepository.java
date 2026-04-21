package com.edgar.examenspring.Repository;

import com.edgar.examenspring.Dto.Jugador.BeanJugador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JugadorRepository extends JpaRepository<BeanJugador, Long> {
}
