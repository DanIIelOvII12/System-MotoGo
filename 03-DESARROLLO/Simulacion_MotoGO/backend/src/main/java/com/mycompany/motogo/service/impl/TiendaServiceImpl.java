package com.mycompany.motogo.service.impl;

import com.mycompany.motogo.domain.Tienda;
import com.mycompany.motogo.repository.TiendaRepository;
import com.mycompany.motogo.service.TiendaService;
import com.mycompany.motogo.service.dto.TiendaDTO;
import com.mycompany.motogo.service.mapper.TiendaMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.motogo.domain.Tienda}.
 */
@Service
@Transactional
public class TiendaServiceImpl implements TiendaService {

    private static final Logger LOG = LoggerFactory.getLogger(TiendaServiceImpl.class);

    private final TiendaRepository tiendaRepository;

    private final TiendaMapper tiendaMapper;

    public TiendaServiceImpl(TiendaRepository tiendaRepository, TiendaMapper tiendaMapper) {
        this.tiendaRepository = tiendaRepository;
        this.tiendaMapper = tiendaMapper;
    }

    @Override
    public TiendaDTO save(TiendaDTO tiendaDTO) {
        LOG.debug("Request to save Tienda : {}", tiendaDTO);
        Tienda tienda = tiendaMapper.toEntity(tiendaDTO);
        tienda = tiendaRepository.save(tienda);
        return tiendaMapper.toDto(tienda);
    }

    @Override
    public TiendaDTO update(TiendaDTO tiendaDTO) {
        LOG.debug("Request to update Tienda : {}", tiendaDTO);
        Tienda tienda = tiendaMapper.toEntity(tiendaDTO);
        tienda = tiendaRepository.save(tienda);
        return tiendaMapper.toDto(tienda);
    }

    @Override
    public Optional<TiendaDTO> partialUpdate(TiendaDTO tiendaDTO) {
        LOG.debug("Request to partially update Tienda : {}", tiendaDTO);

        return tiendaRepository
            .findById(tiendaDTO.getId())
            .map(existingTienda -> {
                tiendaMapper.partialUpdate(existingTienda, tiendaDTO);

                return existingTienda;
            })
            .map(tiendaRepository::save)
            .map(tiendaMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TiendaDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all Tiendas");
        return tiendaRepository.findAll(pageable).map(tiendaMapper::toDto);
    }

    public Page<TiendaDTO> findAllWithEagerRelationships(Pageable pageable) {
        return tiendaRepository.findAllWithEagerRelationships(pageable).map(tiendaMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<TiendaDTO> findOne(Long id) {
        LOG.debug("Request to get Tienda : {}", id);
        return tiendaRepository.findOneWithEagerRelationships(id).map(tiendaMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Tienda : {}", id);
        tiendaRepository.deleteById(id);
    }
}
