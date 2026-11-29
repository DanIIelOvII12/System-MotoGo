package com.mycompany.motogo.repository;

import com.mycompany.motogo.domain.MarcaMoto;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the MarcaMoto entity.
 */
@SuppressWarnings("unused")
@Repository
public interface MarcaMotoRepository extends JpaRepository<MarcaMoto, Long> {}
