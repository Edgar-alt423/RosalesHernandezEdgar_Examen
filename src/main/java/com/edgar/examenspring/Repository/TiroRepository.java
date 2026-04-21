package com.edgar.examenspring.Repository;

import com.edgar.examenspring.Dto.Tiro.BeanTiro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TiroRepository extends JpaRepository<BeanTiro, Long> {
}
