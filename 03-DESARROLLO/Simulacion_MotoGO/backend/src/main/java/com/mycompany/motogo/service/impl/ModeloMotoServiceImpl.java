package com.mycompany.motogo.service.impl;

import com.mycompany.motogo.domain.ModeloMoto;
import com.mycompany.motogo.repository.ModeloMotoRepository;
import com.mycompany.motogo.service.ModeloMotoService;
import com.mycompany.motogo.service.dto.ModeloMotoDTO;
import com.mycompany.motogo.service.mapper.ModeloMotoMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.motogo.domain.ModeloMoto}.
 */
@Service
@Transactional
public class ModeloMotoServiceImpl implements ModeloMotoService {

    private static final Logger LOG = LoggerFactory.getLogger(ModeloMotoServiceImpl.class);

    private final ModeloMotoRepository modeloMotoRepository;

    private final ModeloMotoMapper modeloMotoMapper;

    public ModeloMotoServiceImpl(ModeloMotoRepository modeloMotoRepository, ModeloMotoMapper modeloMotoMapper) {
        this.modeloMotoRepository = modeloMotoRepository;
        this.modeloMotoMapper = modeloMotoMapper;
    }

    @Override
    public ModeloMotoDTO save(ModeloMotoDTO modeloMotoDTO) {
        LOG.debug("Request to save ModeloMoto : {}", modeloMotoDTO);
        ModeloMoto modeloMoto = modeloMotoMapper.toEntity(modeloMotoDTO);
        modeloMoto = modeloMotoRepository.save(modeloMoto);
        return modeloMotoMapper.toDto(modeloMoto);
    }

    @Override
    public ModeloMotoDTO update(ModeloMotoDTO modeloMotoDTO) {
        LOG.debug("Request to update ModeloMoto : {}", modeloMotoDTO);
        ModeloMoto modeloMoto = modeloMotoMapper.toEntity(modeloMotoDTO);
        modeloMoto = modeloMotoRepository.save(modeloMoto);
        return modeloMotoMapper.toDto(modeloMoto);
    }

    @Override
    public Optional<ModeloMotoDTO> partialUpdate(ModeloMotoDTO modeloMotoDTO) {
        LOG.debug("Request to partially update ModeloMoto : {}", modeloMotoDTO);

        return modeloMotoRepository
            .findById(modeloMotoDTO.getId())
            .map(existingModeloMoto -> {
                modeloMotoMapper.partialUpdate(existingModeloMoto, modeloMotoDTO);

                return existingModeloMoto;
            })
            .map(modeloMotoRepository::save)
            .map(modeloMotoMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ModeloMotoDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all ModeloMotos");
        return modeloMotoRepository.findAll(pageable).map(modeloMotoMapper::toDto);
    }

    public Page<ModeloMotoDTO> findAllWithEagerRelationships(Pageable pageable) {
        return modeloMotoRepository.findAllWithEagerRelationships(pageable).map(modeloMotoMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ModeloMotoDTO> findOne(Long id) {
        LOG.debug("Request to get ModeloMoto : {}", id);
        return modeloMotoRepository.findOneWithEagerRelationships(id).map(modeloMotoMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ModeloMoto : {}", id);
        modeloMotoRepository.deleteById(id);
    }
}
