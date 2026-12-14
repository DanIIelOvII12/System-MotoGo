package com.mycompany.motogo.service.impl;

import com.mycompany.motogo.domain.CarritoDetalle;
import com.mycompany.motogo.repository.CarritoDetalleRepository;
import com.mycompany.motogo.service.CarritoDetalleService;
import com.mycompany.motogo.service.dto.CarritoDetalleDTO;
import com.mycompany.motogo.service.mapper.CarritoDetalleMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.motogo.domain.CarritoDetalle}.
 */
@Service
@Transactional
public class CarritoDetalleServiceImpl implements CarritoDetalleService {

    private static final Logger LOG = LoggerFactory.getLogger(CarritoDetalleServiceImpl.class);

    private final CarritoDetalleRepository carritoDetalleRepository;

    private final CarritoDetalleMapper carritoDetalleMapper;

    public CarritoDetalleServiceImpl(CarritoDetalleRepository carritoDetalleRepository, CarritoDetalleMapper carritoDetalleMapper) {
        this.carritoDetalleRepository = carritoDetalleRepository;
        this.carritoDetalleMapper = carritoDetalleMapper;
    }

    @Override
    public CarritoDetalleDTO save(CarritoDetalleDTO carritoDetalleDTO) {
        LOG.debug("Request to save CarritoDetalle : {}", carritoDetalleDTO);
        CarritoDetalle carritoDetalle = carritoDetalleMapper.toEntity(carritoDetalleDTO);
        carritoDetalle = carritoDetalleRepository.save(carritoDetalle);
        return carritoDetalleMapper.toDto(carritoDetalle);
    }

    @Override
    public CarritoDetalleDTO update(CarritoDetalleDTO carritoDetalleDTO) {
        LOG.debug("Request to update CarritoDetalle : {}", carritoDetalleDTO);
        CarritoDetalle carritoDetalle = carritoDetalleMapper.toEntity(carritoDetalleDTO);
        carritoDetalle = carritoDetalleRepository.save(carritoDetalle);
        return carritoDetalleMapper.toDto(carritoDetalle);
    }

    @Override
    public Optional<CarritoDetalleDTO> partialUpdate(CarritoDetalleDTO carritoDetalleDTO) {
        LOG.debug("Request to partially update CarritoDetalle : {}", carritoDetalleDTO);

        return carritoDetalleRepository
            .findById(carritoDetalleDTO.getId())
            .map(existingCarritoDetalle -> {
                carritoDetalleMapper.partialUpdate(existingCarritoDetalle, carritoDetalleDTO);

                return existingCarritoDetalle;
            })
            .map(carritoDetalleRepository::save)
            .map(carritoDetalleMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CarritoDetalleDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all CarritoDetalles");
        return carritoDetalleRepository.findAll(pageable).map(carritoDetalleMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CarritoDetalleDTO> findOne(Long id) {
        LOG.debug("Request to get CarritoDetalle : {}", id);
        return carritoDetalleRepository.findById(id).map(carritoDetalleMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete CarritoDetalle : {}", id);
        carritoDetalleRepository.deleteById(id);
    }
}
