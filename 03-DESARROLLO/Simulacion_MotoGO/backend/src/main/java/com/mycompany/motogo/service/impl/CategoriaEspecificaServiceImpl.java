package com.mycompany.motogo.service.impl;

import com.mycompany.motogo.domain.CategoriaEspecifica;
import com.mycompany.motogo.repository.CategoriaEspecificaRepository;
import com.mycompany.motogo.service.CategoriaEspecificaService;
import com.mycompany.motogo.service.dto.CategoriaEspecificaDTO;
import com.mycompany.motogo.service.mapper.CategoriaEspecificaMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.motogo.domain.CategoriaEspecifica}.
 */
@Service
@Transactional
public class CategoriaEspecificaServiceImpl implements CategoriaEspecificaService {

    private static final Logger LOG = LoggerFactory.getLogger(CategoriaEspecificaServiceImpl.class);

    private final CategoriaEspecificaRepository categoriaEspecificaRepository;

    private final CategoriaEspecificaMapper categoriaEspecificaMapper;

    public CategoriaEspecificaServiceImpl(
        CategoriaEspecificaRepository categoriaEspecificaRepository,
        CategoriaEspecificaMapper categoriaEspecificaMapper
    ) {
        this.categoriaEspecificaRepository = categoriaEspecificaRepository;
        this.categoriaEspecificaMapper = categoriaEspecificaMapper;
    }

    @Override
    public CategoriaEspecificaDTO save(CategoriaEspecificaDTO categoriaEspecificaDTO) {
        LOG.debug("Request to save CategoriaEspecifica : {}", categoriaEspecificaDTO);
        CategoriaEspecifica categoriaEspecifica = categoriaEspecificaMapper.toEntity(categoriaEspecificaDTO);
        categoriaEspecifica = categoriaEspecificaRepository.save(categoriaEspecifica);
        return categoriaEspecificaMapper.toDto(categoriaEspecifica);
    }

    @Override
    public CategoriaEspecificaDTO update(CategoriaEspecificaDTO categoriaEspecificaDTO) {
        LOG.debug("Request to update CategoriaEspecifica : {}", categoriaEspecificaDTO);
        CategoriaEspecifica categoriaEspecifica = categoriaEspecificaMapper.toEntity(categoriaEspecificaDTO);
        categoriaEspecifica = categoriaEspecificaRepository.save(categoriaEspecifica);
        return categoriaEspecificaMapper.toDto(categoriaEspecifica);
    }

    @Override
    public Optional<CategoriaEspecificaDTO> partialUpdate(CategoriaEspecificaDTO categoriaEspecificaDTO) {
        LOG.debug("Request to partially update CategoriaEspecifica : {}", categoriaEspecificaDTO);

        return categoriaEspecificaRepository
            .findById(categoriaEspecificaDTO.getId())
            .map(existingCategoriaEspecifica -> {
                categoriaEspecificaMapper.partialUpdate(existingCategoriaEspecifica, categoriaEspecificaDTO);

                return existingCategoriaEspecifica;
            })
            .map(categoriaEspecificaRepository::save)
            .map(categoriaEspecificaMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CategoriaEspecificaDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all CategoriaEspecificas");
        return categoriaEspecificaRepository.findAll(pageable).map(categoriaEspecificaMapper::toDto);
    }

    public Page<CategoriaEspecificaDTO> findAllWithEagerRelationships(Pageable pageable) {
        return categoriaEspecificaRepository.findAllWithEagerRelationships(pageable).map(categoriaEspecificaMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CategoriaEspecificaDTO> findOne(Long id) {
        LOG.debug("Request to get CategoriaEspecifica : {}", id);
        return categoriaEspecificaRepository.findOneWithEagerRelationships(id).map(categoriaEspecificaMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete CategoriaEspecifica : {}", id);
        categoriaEspecificaRepository.deleteById(id);
    }
}
