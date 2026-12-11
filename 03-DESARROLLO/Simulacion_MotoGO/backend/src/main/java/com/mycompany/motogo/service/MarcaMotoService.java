package com.mycompany.motogo.service;

import com.mycompany.motogo.service.dto.MarcaMotoDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.mycompany.motogo.domain.MarcaMoto}.
 */
public interface MarcaMotoService {
    /**
     * Save a marcaMoto.
     *
     * @param marcaMotoDTO the entity to save.
     * @return the persisted entity.
     */
    MarcaMotoDTO save(MarcaMotoDTO marcaMotoDTO);

    /**
     * Updates a marcaMoto.
     *
     * @param marcaMotoDTO the entity to update.
     * @return the persisted entity.
     */
    MarcaMotoDTO update(MarcaMotoDTO marcaMotoDTO);

    /**
     * Partially updates a marcaMoto.
     *
     * @param marcaMotoDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<MarcaMotoDTO> partialUpdate(MarcaMotoDTO marcaMotoDTO);

    /**
     * Get all the marcaMotos.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<MarcaMotoDTO> findAll(Pageable pageable);

    /**
     * Get the "id" marcaMoto.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<MarcaMotoDTO> findOne(Long id);

    /**
     * Delete the "id" marcaMoto.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
