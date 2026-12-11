package com.mycompany.motogo.service;

import com.mycompany.motogo.service.dto.TiendaDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.mycompany.motogo.domain.Tienda}.
 */
public interface TiendaService {
    /**
     * Save a tienda.
     *
     * @param tiendaDTO the entity to save.
     * @return the persisted entity.
     */
    TiendaDTO save(TiendaDTO tiendaDTO);

    /**
     * Updates a tienda.
     *
     * @param tiendaDTO the entity to update.
     * @return the persisted entity.
     */
    TiendaDTO update(TiendaDTO tiendaDTO);

    /**
     * Partially updates a tienda.
     *
     * @param tiendaDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<TiendaDTO> partialUpdate(TiendaDTO tiendaDTO);

    /**
     * Get all the tiendas.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<TiendaDTO> findAll(Pageable pageable);

    /**
     * Get all the tiendas with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<TiendaDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" tienda.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<TiendaDTO> findOne(Long id);

    /**
     * Delete the "id" tienda.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
