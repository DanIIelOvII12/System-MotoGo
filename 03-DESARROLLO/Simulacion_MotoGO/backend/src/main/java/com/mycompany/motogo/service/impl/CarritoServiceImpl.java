package com.mycompany.motogo.service.impl;

import com.mycompany.motogo.domain.Carrito;
import com.mycompany.motogo.repository.CarritoRepository;
import com.mycompany.motogo.service.CarritoService;
import com.mycompany.motogo.service.dto.CarritoDTO;
import com.mycompany.motogo.service.mapper.CarritoMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.motogo.domain.Carrito}.
 */
@Service
@Transactional
public class CarritoServiceImpl implements CarritoService {

    private static final Logger LOG = LoggerFactory.getLogger(CarritoServiceImpl.class);

    private final CarritoRepository carritoRepository;

    private final CarritoMapper carritoMapper;

    public CarritoServiceImpl(CarritoRepository carritoRepository, CarritoMapper carritoMapper) {
        this.carritoRepository = carritoRepository;
        this.carritoMapper = carritoMapper;
    }

    @Override
    public CarritoDTO save(CarritoDTO carritoDTO) {
        LOG.debug("Request to save Carrito : {}", carritoDTO);
        Carrito carrito = carritoMapper.toEntity(carritoDTO);
        carrito = carritoRepository.save(carrito);
        return carritoMapper.toDto(carrito);
    }

    @Override
    public CarritoDTO update(CarritoDTO carritoDTO) {
        LOG.debug("Request to update Carrito : {}", carritoDTO);
        Carrito carrito = carritoMapper.toEntity(carritoDTO);
        carrito = carritoRepository.save(carrito);
        return carritoMapper.toDto(carrito);
    }

    @Override
    public Optional<CarritoDTO> partialUpdate(CarritoDTO carritoDTO) {
        LOG.debug("Request to partially update Carrito : {}", carritoDTO);

        return carritoRepository
            .findById(carritoDTO.getId())
            .map(existingCarrito -> {
                carritoMapper.partialUpdate(existingCarrito, carritoDTO);

                return existingCarrito;
            })
            .map(carritoRepository::save)
            .map(carritoMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CarritoDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all Carritos");
        return carritoRepository.findAll(pageable).map(carritoMapper::toDto);
    }

    public Page<CarritoDTO> findAllWithEagerRelationships(Pageable pageable) {
        return carritoRepository.findAllWithEagerRelationships(pageable).map(carritoMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CarritoDTO> findOne(Long id) {
        LOG.debug("Request to get Carrito : {}", id);
        return carritoRepository.findOneWithEagerRelationships(id).map(carritoMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Carrito : {}", id);
        carritoRepository.deleteById(id);
    }
}
