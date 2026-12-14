package com.mycompany.motogo.service.impl;

import com.mycompany.motogo.domain.Repartidor;
import com.mycompany.motogo.repository.RepartidorRepository;
import com.mycompany.motogo.service.RepartidorService;
import com.mycompany.motogo.service.dto.RepartidorDTO;
import com.mycompany.motogo.service.mapper.RepartidorMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.motogo.domain.Repartidor}.
 */
@Service
@Transactional
public class RepartidorServiceImpl implements RepartidorService {

    private static final Logger LOG = LoggerFactory.getLogger(RepartidorServiceImpl.class);

    private final RepartidorRepository repartidorRepository;

    private final RepartidorMapper repartidorMapper;

    public RepartidorServiceImpl(RepartidorRepository repartidorRepository, RepartidorMapper repartidorMapper) {
        this.repartidorRepository = repartidorRepository;
        this.repartidorMapper = repartidorMapper;
    }

    @Override
    public RepartidorDTO save(RepartidorDTO repartidorDTO) {
        LOG.debug("Request to save Repartidor : {}", repartidorDTO);
        Repartidor repartidor = repartidorMapper.toEntity(repartidorDTO);
        repartidor = repartidorRepository.save(repartidor);
        return repartidorMapper.toDto(repartidor);
    }

    @Override
    public RepartidorDTO update(RepartidorDTO repartidorDTO) {
        LOG.debug("Request to update Repartidor : {}", repartidorDTO);
        Repartidor repartidor = repartidorMapper.toEntity(repartidorDTO);
        repartidor = repartidorRepository.save(repartidor);
        return repartidorMapper.toDto(repartidor);
    }

    @Override
    public Optional<RepartidorDTO> partialUpdate(RepartidorDTO repartidorDTO) {
        LOG.debug("Request to partially update Repartidor : {}", repartidorDTO);

        return repartidorRepository
            .findById(repartidorDTO.getId())
            .map(existingRepartidor -> {
                repartidorMapper.partialUpdate(existingRepartidor, repartidorDTO);

                return existingRepartidor;
            })
            .map(repartidorRepository::save)
            .map(repartidorMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RepartidorDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all Repartidors");
        return repartidorRepository.findAll(pageable).map(repartidorMapper::toDto);
    }

    public Page<RepartidorDTO> findAllWithEagerRelationships(Pageable pageable) {
        return repartidorRepository.findAllWithEagerRelationships(pageable).map(repartidorMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<RepartidorDTO> findOne(Long id) {
        LOG.debug("Request to get Repartidor : {}", id);
        return repartidorRepository.findOneWithEagerRelationships(id).map(repartidorMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Repartidor : {}", id);
        repartidorRepository.deleteById(id);
    }
}
