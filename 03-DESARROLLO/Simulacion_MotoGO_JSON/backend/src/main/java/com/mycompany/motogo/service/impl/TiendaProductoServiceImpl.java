package com.mycompany.motogo.service.impl;

import com.mycompany.motogo.domain.TiendaProducto;
import com.mycompany.motogo.repository.TiendaProductoRepository;
import com.mycompany.motogo.service.TiendaProductoService;
import com.mycompany.motogo.service.dto.TiendaProductoDTO;
import com.mycompany.motogo.service.mapper.TiendaProductoMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.motogo.domain.TiendaProducto}.
 */
@Service
@Transactional
public class TiendaProductoServiceImpl implements TiendaProductoService {

    private static final Logger LOG = LoggerFactory.getLogger(TiendaProductoServiceImpl.class);

    private final TiendaProductoRepository tiendaProductoRepository;

    private final TiendaProductoMapper tiendaProductoMapper;

    public TiendaProductoServiceImpl(TiendaProductoRepository tiendaProductoRepository, TiendaProductoMapper tiendaProductoMapper) {
        this.tiendaProductoRepository = tiendaProductoRepository;
        this.tiendaProductoMapper = tiendaProductoMapper;
    }

    @Override
    public TiendaProductoDTO save(TiendaProductoDTO tiendaProductoDTO) {
        LOG.debug("Request to save TiendaProducto : {}", tiendaProductoDTO);
        TiendaProducto tiendaProducto = tiendaProductoMapper.toEntity(tiendaProductoDTO);
        tiendaProducto = tiendaProductoRepository.save(tiendaProducto);
        return tiendaProductoMapper.toDto(tiendaProducto);
    }

    @Override
    public TiendaProductoDTO update(TiendaProductoDTO tiendaProductoDTO) {
        LOG.debug("Request to update TiendaProducto : {}", tiendaProductoDTO);
        TiendaProducto tiendaProducto = tiendaProductoMapper.toEntity(tiendaProductoDTO);
        tiendaProducto = tiendaProductoRepository.save(tiendaProducto);
        return tiendaProductoMapper.toDto(tiendaProducto);
    }

    @Override
    public Optional<TiendaProductoDTO> partialUpdate(TiendaProductoDTO tiendaProductoDTO) {
        LOG.debug("Request to partially update TiendaProducto : {}", tiendaProductoDTO);

        return tiendaProductoRepository
            .findById(tiendaProductoDTO.getId())
            .map(existingTiendaProducto -> {
                tiendaProductoMapper.partialUpdate(existingTiendaProducto, tiendaProductoDTO);

                return existingTiendaProducto;
            })
            .map(tiendaProductoRepository::save)
            .map(tiendaProductoMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TiendaProductoDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all TiendaProductos");
        return tiendaProductoRepository.findAll(pageable).map(tiendaProductoMapper::toDto);
    }

    public Page<TiendaProductoDTO> findAllWithEagerRelationships(Pageable pageable) {
        return tiendaProductoRepository.findAllWithEagerRelationships(pageable).map(tiendaProductoMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<TiendaProductoDTO> findOne(Long id) {
        LOG.debug("Request to get TiendaProducto : {}", id);
        return tiendaProductoRepository.findOneWithEagerRelationships(id).map(tiendaProductoMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete TiendaProducto : {}", id);
        tiendaProductoRepository.deleteById(id);
    }
}
