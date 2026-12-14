package com.mycompany.motogo.service;

import com.mycompany.motogo.service.dto.TiendaProductoDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.mycompany.motogo.domain.TiendaProducto}.
 */
public interface TiendaProductoService {
    /**
     * Save a tiendaProducto.
     *
     * @param tiendaProductoDTO the entity to save.
     * @return the persisted entity.
     */
    TiendaProductoDTO save(TiendaProductoDTO tiendaProductoDTO);

    /**
     * Updates a tiendaProducto.
     *
     * @param tiendaProductoDTO the entity to update.
     * @return the persisted entity.
     */
    TiendaProductoDTO update(TiendaProductoDTO tiendaProductoDTO);

    /**
     * Partially updates a tiendaProducto.
     *
     * @param tiendaProductoDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<TiendaProductoDTO> partialUpdate(TiendaProductoDTO tiendaProductoDTO);

    /**
     * Get all the tiendaProductos.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<TiendaProductoDTO> findAll(Pageable pageable);

    /**
     * Get all the tiendaProductos with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<TiendaProductoDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" tiendaProducto.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<TiendaProductoDTO> findOne(Long id);

    /**
     * Delete the "id" tiendaProducto.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
