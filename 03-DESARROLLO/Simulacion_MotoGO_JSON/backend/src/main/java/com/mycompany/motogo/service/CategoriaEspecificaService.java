package com.mycompany.motogo.service;

import com.mycompany.motogo.service.dto.CategoriaEspecificaDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.mycompany.motogo.domain.CategoriaEspecifica}.
 */
public interface CategoriaEspecificaService {
    /**
     * Save a categoriaEspecifica.
     *
     * @param categoriaEspecificaDTO the entity to save.
     * @return the persisted entity.
     */
    CategoriaEspecificaDTO save(CategoriaEspecificaDTO categoriaEspecificaDTO);

    /**
     * Updates a categoriaEspecifica.
     *
     * @param categoriaEspecificaDTO the entity to update.
     * @return the persisted entity.
     */
    CategoriaEspecificaDTO update(CategoriaEspecificaDTO categoriaEspecificaDTO);

    /**
     * Partially updates a categoriaEspecifica.
     *
     * @param categoriaEspecificaDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<CategoriaEspecificaDTO> partialUpdate(CategoriaEspecificaDTO categoriaEspecificaDTO);

    /**
     * Get all the categoriaEspecificas.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<CategoriaEspecificaDTO> findAll(Pageable pageable);

    /**
     * Get all the categoriaEspecificas with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<CategoriaEspecificaDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" categoriaEspecifica.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<CategoriaEspecificaDTO> findOne(Long id);

    /**
     * Delete the "id" categoriaEspecifica.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
