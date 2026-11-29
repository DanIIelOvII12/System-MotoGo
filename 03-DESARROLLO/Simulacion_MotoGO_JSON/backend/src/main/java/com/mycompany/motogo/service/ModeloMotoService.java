package com.mycompany.motogo.service;

import com.mycompany.motogo.service.dto.ModeloMotoDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.mycompany.motogo.domain.ModeloMoto}.
 */
public interface ModeloMotoService {
    /**
     * Save a modeloMoto.
     *
     * @param modeloMotoDTO the entity to save.
     * @return the persisted entity.
     */
    ModeloMotoDTO save(ModeloMotoDTO modeloMotoDTO);

    /**
     * Updates a modeloMoto.
     *
     * @param modeloMotoDTO the entity to update.
     * @return the persisted entity.
     */
    ModeloMotoDTO update(ModeloMotoDTO modeloMotoDTO);

    /**
     * Partially updates a modeloMoto.
     *
     * @param modeloMotoDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ModeloMotoDTO> partialUpdate(ModeloMotoDTO modeloMotoDTO);

    /**
     * Get all the modeloMotos.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ModeloMotoDTO> findAll(Pageable pageable);

    /**
     * Get all the modeloMotos with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ModeloMotoDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" modeloMoto.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ModeloMotoDTO> findOne(Long id);

    /**
     * Delete the "id" modeloMoto.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
