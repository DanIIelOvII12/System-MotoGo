package com.mycompany.motogo.repository;

import com.mycompany.motogo.domain.TiendaCategoria;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the TiendaCategoria entity.
 */
@SuppressWarnings("unused")
@Repository
public interface TiendaCategoriaRepository extends JpaRepository<TiendaCategoria, Long> {}
