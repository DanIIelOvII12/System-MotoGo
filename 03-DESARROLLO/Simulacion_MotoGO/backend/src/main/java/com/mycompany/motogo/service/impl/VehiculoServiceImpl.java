package com.mycompany.motogo.service.impl;

import com.mycompany.motogo.domain.Vehiculo;
import com.mycompany.motogo.repository.VehiculoRepository;
import com.mycompany.motogo.service.VehiculoService;
import com.mycompany.motogo.service.dto.VehiculoDTO;
import com.mycompany.motogo.service.mapper.VehiculoMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.motogo.domain.Vehiculo}.
 */
@Service
@Transactional
public class VehiculoServiceImpl implements VehiculoService {

    private static final Logger LOG = LoggerFactory.getLogger(VehiculoServiceImpl.class);

    private final VehiculoRepository vehiculoRepository;

    private final VehiculoMapper vehiculoMapper;

    public VehiculoServiceImpl(VehiculoRepository vehiculoRepository, VehiculoMapper vehiculoMapper) {
        this.vehiculoRepository = vehiculoRepository;
        this.vehiculoMapper = vehiculoMapper;
    }

    @Override
    public VehiculoDTO save(VehiculoDTO vehiculoDTO) {
        LOG.debug("Request to save Vehiculo : {}", vehiculoDTO);
        Vehiculo vehiculo = vehiculoMapper.toEntity(vehiculoDTO);
        vehiculo = vehiculoRepository.save(vehiculo);
        return vehiculoMapper.toDto(vehiculo);
    }

    @Override
    public VehiculoDTO update(VehiculoDTO vehiculoDTO) {
        LOG.debug("Request to update Vehiculo : {}", vehiculoDTO);
        Vehiculo vehiculo = vehiculoMapper.toEntity(vehiculoDTO);
        vehiculo = vehiculoRepository.save(vehiculo);
        return vehiculoMapper.toDto(vehiculo);
    }

    @Override
    public Optional<VehiculoDTO> partialUpdate(VehiculoDTO vehiculoDTO) {
        LOG.debug("Request to partially update Vehiculo : {}", vehiculoDTO);

        return vehiculoRepository
            .findById(vehiculoDTO.getId())
            .map(existingVehiculo -> {
                vehiculoMapper.partialUpdate(existingVehiculo, vehiculoDTO);

                return existingVehiculo;
            })
            .map(vehiculoRepository::save)
            .map(vehiculoMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<VehiculoDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all Vehiculos");
        return vehiculoRepository.findAll(pageable).map(vehiculoMapper::toDto);
    }

    public Page<VehiculoDTO> findAllWithEagerRelationships(Pageable pageable) {
        return vehiculoRepository.findAllWithEagerRelationships(pageable).map(vehiculoMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<VehiculoDTO> findOne(Long id) {
        LOG.debug("Request to get Vehiculo : {}", id);
        return vehiculoRepository.findOneWithEagerRelationships(id).map(vehiculoMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Vehiculo : {}", id);
        vehiculoRepository.deleteById(id);
    }
}
