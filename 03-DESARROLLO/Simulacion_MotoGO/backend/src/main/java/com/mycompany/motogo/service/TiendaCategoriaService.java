package com.mycompany.motogo.service;

import com.mycompany.motogo.service.dto.TiendaCategoriaDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.mycompany.motogo.domain.TiendaCategoria}.
 */
public interface TiendaCategoriaService {
    /**
     * Save a tiendaCategoria.
     *
     * @param tiendaCategoriaDTO the entity to save.
     * @return the persisted entity.
     */
    TiendaCategoriaDTO save(TiendaCategoriaDTO tiendaCategoriaDTO);

    /**
     * Updates a tiendaCategoria.
     *
     * @param tiendaCategoriaDTO the entity to update.
     * @return the persisted entity.
     */
    TiendaCategoriaDTO update(TiendaCategoriaDTO tiendaCategoriaDTO);

    /**
     * Partially updates a tiendaCategoria.
     *
     * @param tiendaCategoriaDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<TiendaCategoriaDTO> partialUpdate(TiendaCategoriaDTO tiendaCategoriaDTO);

    /**
     * Get all the tiendaCategorias.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<TiendaCategoriaDTO> findAll(Pageable pageable);

    /**
     * Get the "id" tiendaCategoria.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<TiendaCategoriaDTO> findOne(Long id);

    /**
     * Delete the "id" tiendaCategoria.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
