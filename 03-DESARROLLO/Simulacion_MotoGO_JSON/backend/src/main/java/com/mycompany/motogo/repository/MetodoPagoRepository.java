package com.mycompany.motogo.repository;

import com.mycompany.motogo.domain.MetodoPago;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the MetodoPago entity.
 */
@SuppressWarnings("unused")
@Repository
public interface MetodoPagoRepository extends JpaRepository<MetodoPago, Long> {}
