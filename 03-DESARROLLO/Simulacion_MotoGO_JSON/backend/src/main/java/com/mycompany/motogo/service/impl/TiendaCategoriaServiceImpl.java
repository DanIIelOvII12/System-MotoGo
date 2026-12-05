package com.mycompany.motogo.service.impl;

import com.mycompany.motogo.domain.TiendaCategoria;
import com.mycompany.motogo.repository.TiendaCategoriaRepository;
import com.mycompany.motogo.service.TiendaCategoriaService;
import com.mycompany.motogo.service.dto.TiendaCategoriaDTO;
import com.mycompany.motogo.service.mapper.TiendaCategoriaMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.motogo.domain.TiendaCategoria}.
 */
@Service
@Transactional
public class TiendaCategoriaServiceImpl implements TiendaCategoriaService {

    private static final Logger LOG = LoggerFactory.getLogger(TiendaCategoriaServiceImpl.class);

    private final TiendaCategoriaRepository tiendaCategoriaRepository;

    private final TiendaCategoriaMapper tiendaCategoriaMapper;

    public TiendaCategoriaServiceImpl(TiendaCategoriaRepository tiendaCategoriaRepository, TiendaCategoriaMapper tiendaCategoriaMapper) {
        this.tiendaCategoriaRepository = tiendaCategoriaRepository;
        this.tiendaCategoriaMapper = tiendaCategoriaMapper;
    }

    @Override
    public TiendaCategoriaDTO save(TiendaCategoriaDTO tiendaCategoriaDTO) {
        LOG.debug("Request to save TiendaCategoria : {}", tiendaCategoriaDTO);
        TiendaCategoria tiendaCategoria = tiendaCategoriaMapper.toEntity(tiendaCategoriaDTO);
        tiendaCategoria = tiendaCategoriaRepository.save(tiendaCategoria);
        return tiendaCategoriaMapper.toDto(tiendaCategoria);
    }

    @Override
    public TiendaCategoriaDTO update(TiendaCategoriaDTO tiendaCategoriaDTO) {
        LOG.debug("Request to update TiendaCategoria : {}", tiendaCategoriaDTO);
        TiendaCategoria tiendaCategoria = tiendaCategoriaMapper.toEntity(tiendaCategoriaDTO);
        tiendaCategoria = tiendaCategoriaRepository.save(tiendaCategoria);
        return tiendaCategoriaMapper.toDto(tiendaCategoria);
    }

    @Override
    public Optional<TiendaCategoriaDTO> partialUpdate(TiendaCategoriaDTO tiendaCategoriaDTO) {
        LOG.debug("Request to partially update TiendaCategoria : {}", tiendaCategoriaDTO);

        return tiendaCategoriaRepository
            .findById(tiendaCategoriaDTO.getId())
            .map(existingTiendaCategoria -> {
                tiendaCategoriaMapper.partialUpdate(existingTiendaCategoria, tiendaCategoriaDTO);

                return existingTiendaCategoria;
            })
            .map(tiendaCategoriaRepository::save)
            .map(tiendaCategoriaMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TiendaCategoriaDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all TiendaCategorias");
        return tiendaCategoriaRepository.findAll(pageable).map(tiendaCategoriaMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<TiendaCategoriaDTO> findOne(Long id) {
        LOG.debug("Request to get TiendaCategoria : {}", id);
        return tiendaCategoriaRepository.findById(id).map(tiendaCategoriaMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete TiendaCategoria : {}", id);
        tiendaCategoriaRepository.deleteById(id);
    }
}
