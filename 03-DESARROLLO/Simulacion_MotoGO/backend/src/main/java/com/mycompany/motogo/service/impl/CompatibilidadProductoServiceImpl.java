package com.mycompany.motogo.service.impl;

import com.mycompany.motogo.domain.CompatibilidadProducto;
import com.mycompany.motogo.repository.CompatibilidadProductoRepository;
import com.mycompany.motogo.service.CompatibilidadProductoService;
import com.mycompany.motogo.service.dto.CompatibilidadProductoDTO;
import com.mycompany.motogo.service.mapper.CompatibilidadProductoMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.motogo.domain.CompatibilidadProducto}.
 */
@Service
@Transactional
public class CompatibilidadProductoServiceImpl implements CompatibilidadProductoService {

    private static final Logger LOG = LoggerFactory.getLogger(CompatibilidadProductoServiceImpl.class);

    private final CompatibilidadProductoRepository compatibilidadProductoRepository;

    private final CompatibilidadProductoMapper compatibilidadProductoMapper;

    public CompatibilidadProductoServiceImpl(
        CompatibilidadProductoRepository compatibilidadProductoRepository,
        CompatibilidadProductoMapper compatibilidadProductoMapper
    ) {
        this.compatibilidadProductoRepository = compatibilidadProductoRepository;
        this.compatibilidadProductoMapper = compatibilidadProductoMapper;
    }

    @Override
    public CompatibilidadProductoDTO save(CompatibilidadProductoDTO compatibilidadProductoDTO) {
        LOG.debug("Request to save CompatibilidadProducto : {}", compatibilidadProductoDTO);
        CompatibilidadProducto compatibilidadProducto = compatibilidadProductoMapper.toEntity(compatibilidadProductoDTO);
        compatibilidadProducto = compatibilidadProductoRepository.save(compatibilidadProducto);
        return compatibilidadProductoMapper.toDto(compatibilidadProducto);
    }

    @Override
    public CompatibilidadProductoDTO update(CompatibilidadProductoDTO compatibilidadProductoDTO) {
        LOG.debug("Request to update CompatibilidadProducto : {}", compatibilidadProductoDTO);
        CompatibilidadProducto compatibilidadProducto = compatibilidadProductoMapper.toEntity(compatibilidadProductoDTO);
        compatibilidadProducto = compatibilidadProductoRepository.save(compatibilidadProducto);
        return compatibilidadProductoMapper.toDto(compatibilidadProducto);
    }

    @Override
    public Optional<CompatibilidadProductoDTO> partialUpdate(CompatibilidadProductoDTO compatibilidadProductoDTO) {
        LOG.debug("Request to partially update CompatibilidadProducto : {}", compatibilidadProductoDTO);

        return compatibilidadProductoRepository
            .findById(compatibilidadProductoDTO.getId())
            .map(existingCompatibilidadProducto -> {
                compatibilidadProductoMapper.partialUpdate(existingCompatibilidadProducto, compatibilidadProductoDTO);

                return existingCompatibilidadProducto;
            })
            .map(compatibilidadProductoRepository::save)
            .map(compatibilidadProductoMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CompatibilidadProductoDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all CompatibilidadProductos");
        return compatibilidadProductoRepository.findAll(pageable).map(compatibilidadProductoMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CompatibilidadProductoDTO> findOne(Long id) {
        LOG.debug("Request to get CompatibilidadProducto : {}", id);
        return compatibilidadProductoRepository.findById(id).map(compatibilidadProductoMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete CompatibilidadProducto : {}", id);
        compatibilidadProductoRepository.deleteById(id);
    }
}
