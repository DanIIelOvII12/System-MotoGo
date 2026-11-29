package com.mycompany.motogo.service.impl;

import com.mycompany.motogo.domain.MarcaMoto;
import com.mycompany.motogo.repository.MarcaMotoRepository;
import com.mycompany.motogo.service.MarcaMotoService;
import com.mycompany.motogo.service.dto.MarcaMotoDTO;
import com.mycompany.motogo.service.mapper.MarcaMotoMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.motogo.domain.MarcaMoto}.
 */
@Service
@Transactional
public class MarcaMotoServiceImpl implements MarcaMotoService {

    private static final Logger LOG = LoggerFactory.getLogger(MarcaMotoServiceImpl.class);

    private final MarcaMotoRepository marcaMotoRepository;

    private final MarcaMotoMapper marcaMotoMapper;

    public MarcaMotoServiceImpl(MarcaMotoRepository marcaMotoRepository, MarcaMotoMapper marcaMotoMapper) {
        this.marcaMotoRepository = marcaMotoRepository;
        this.marcaMotoMapper = marcaMotoMapper;
    }

    @Override
    public MarcaMotoDTO save(MarcaMotoDTO marcaMotoDTO) {
        LOG.debug("Request to save MarcaMoto : {}", marcaMotoDTO);
        MarcaMoto marcaMoto = marcaMotoMapper.toEntity(marcaMotoDTO);
        marcaMoto = marcaMotoRepository.save(marcaMoto);
        return marcaMotoMapper.toDto(marcaMoto);
    }

    @Override
    public MarcaMotoDTO update(MarcaMotoDTO marcaMotoDTO) {
        LOG.debug("Request to update MarcaMoto : {}", marcaMotoDTO);
        MarcaMoto marcaMoto = marcaMotoMapper.toEntity(marcaMotoDTO);
        marcaMoto = marcaMotoRepository.save(marcaMoto);
        return marcaMotoMapper.toDto(marcaMoto);
    }

    @Override
    public Optional<MarcaMotoDTO> partialUpdate(MarcaMotoDTO marcaMotoDTO) {
        LOG.debug("Request to partially update MarcaMoto : {}", marcaMotoDTO);

        return marcaMotoRepository
            .findById(marcaMotoDTO.getId())
            .map(existingMarcaMoto -> {
                marcaMotoMapper.partialUpdate(existingMarcaMoto, marcaMotoDTO);

                return existingMarcaMoto;
            })
            .map(marcaMotoRepository::save)
            .map(marcaMotoMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<MarcaMotoDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all MarcaMotos");
        return marcaMotoRepository.findAll(pageable).map(marcaMotoMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MarcaMotoDTO> findOne(Long id) {
        LOG.debug("Request to get MarcaMoto : {}", id);
        return marcaMotoRepository.findById(id).map(marcaMotoMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete MarcaMoto : {}", id);
        marcaMotoRepository.deleteById(id);
    }
}
