package com.mycompany.motogo.service;

import com.mycompany.motogo.service.dto.RepartidorDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.mycompany.motogo.domain.Repartidor}.
 */
public interface RepartidorService {
    /**
     * Save a repartidor.
     *
     * @param repartidorDTO the entity to save.
     * @return the persisted entity.
     */
    RepartidorDTO save(RepartidorDTO repartidorDTO);

    /**
     * Updates a repartidor.
     *
     * @param repartidorDTO the entity to update.
     * @return the persisted entity.
     */
    RepartidorDTO update(RepartidorDTO repartidorDTO);

    /**
     * Partially updates a repartidor.
     *
     * @param repartidorDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<RepartidorDTO> partialUpdate(RepartidorDTO repartidorDTO);

    /**
     * Get all the repartidors.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<RepartidorDTO> findAll(Pageable pageable);

    /**
     * Get all the repartidors with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<RepartidorDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" repartidor.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<RepartidorDTO> findOne(Long id);

    /**
     * Delete the "id" repartidor.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
