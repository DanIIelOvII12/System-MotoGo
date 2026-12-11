package com.mycompany.motogo.repository;

import com.mycompany.motogo.domain.CarritoDetalle;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the CarritoDetalle entity.
 */
@SuppressWarnings("unused")
@Repository
public interface CarritoDetalleRepository extends JpaRepository<CarritoDetalle, Long> {}
