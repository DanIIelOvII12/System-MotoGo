package com.mycompany.motogo.service;

import com.mycompany.motogo.service.dto.CompatibilidadProductoDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.mycompany.motogo.domain.CompatibilidadProducto}.
 */
public interface CompatibilidadProductoService {
    /**
     * Save a compatibilidadProducto.
     *
     * @param compatibilidadProductoDTO the entity to save.
     * @return the persisted entity.
     */
    CompatibilidadProductoDTO save(CompatibilidadProductoDTO compatibilidadProductoDTO);

    /**
     * Updates a compatibilidadProducto.
     *
     * @param compatibilidadProductoDTO the entity to update.
     * @return the persisted entity.
     */
    CompatibilidadProductoDTO update(CompatibilidadProductoDTO compatibilidadProductoDTO);

    /**
     * Partially updates a compatibilidadProducto.
     *
     * @param compatibilidadProductoDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<CompatibilidadProductoDTO> partialUpdate(CompatibilidadProductoDTO compatibilidadProductoDTO);

    /**
     * Get all the compatibilidadProductos.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<CompatibilidadProductoDTO> findAll(Pageable pageable);

    /**
     * Get the "id" compatibilidadProducto.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<CompatibilidadProductoDTO> findOne(Long id);

    /**
     * Delete the "id" compatibilidadProducto.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
