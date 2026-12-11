package com.mycompany.motogo.repository;

import com.mycompany.motogo.domain.CompatibilidadProducto;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the CompatibilidadProducto entity.
 */
@SuppressWarnings("unused")
@Repository
public interface CompatibilidadProductoRepository extends JpaRepository<CompatibilidadProducto, Long> {}
