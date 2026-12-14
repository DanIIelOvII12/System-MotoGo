package com.mycompany.motogo.service;

import com.mycompany.motogo.service.dto.CarritoDetalleDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.mycompany.motogo.domain.CarritoDetalle}.
 */
public interface CarritoDetalleService {
    /**
     * Save a carritoDetalle.
     *
     * @param carritoDetalleDTO the entity to save.
     * @return the persisted entity.
     */
    CarritoDetalleDTO save(CarritoDetalleDTO carritoDetalleDTO);

    /**
     * Updates a carritoDetalle.
     *
     * @param carritoDetalleDTO the entity to update.
     * @return the persisted entity.
     */
    CarritoDetalleDTO update(CarritoDetalleDTO carritoDetalleDTO);

    /**
     * Partially updates a carritoDetalle.
     *
     * @param carritoDetalleDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<CarritoDetalleDTO> partialUpdate(CarritoDetalleDTO carritoDetalleDTO);

    /**
     * Get all the carritoDetalles.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<CarritoDetalleDTO> findAll(Pageable pageable);

    /**
     * Get the "id" carritoDetalle.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<CarritoDetalleDTO> findOne(Long id);

    /**
     * Delete the "id" carritoDetalle.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
