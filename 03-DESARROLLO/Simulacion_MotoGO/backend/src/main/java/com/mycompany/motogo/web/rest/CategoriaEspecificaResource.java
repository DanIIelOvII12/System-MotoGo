package com.mycompany.motogo.web.rest;

import com.mycompany.motogo.repository.CategoriaEspecificaRepository;
import com.mycompany.motogo.security.AuthoritiesConstants;
import com.mycompany.motogo.service.CategoriaEspecificaService;
import com.mycompany.motogo.service.dto.CategoriaEspecificaDTO;
import com.mycompany.motogo.web.rest.errors.BadRequestAlertException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.mycompany.motogo.domain.CategoriaEspecifica}.
 */
@RestController
@RequestMapping("/api/categoria-especificas")
public class CategoriaEspecificaResource {

    private static final Logger LOG = LoggerFactory.getLogger(CategoriaEspecificaResource.class);

    private static final String ENTITY_NAME = "categoriaEspecifica";

    @Value("${jhipster.clientApp.name:motoGO}")
    private String applicationName;

    private final CategoriaEspecificaService categoriaEspecificaService;

    private final CategoriaEspecificaRepository categoriaEspecificaRepository;

    public CategoriaEspecificaResource(
        CategoriaEspecificaService categoriaEspecificaService,
        CategoriaEspecificaRepository categoriaEspecificaRepository
    ) {
        this.categoriaEspecificaService = categoriaEspecificaService;
        this.categoriaEspecificaRepository = categoriaEspecificaRepository;
    }

    /**
     * {@code POST  /categoria-especificas} : Create a new categoriaEspecifica.
     *
     * @param categoriaEspecificaDTO the categoriaEspecificaDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new categoriaEspecificaDTO, or with status {@code 400 (Bad Request)} if the categoriaEspecifica already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    @PreAuthorize("hasAnyAuthority(\"" + AuthoritiesConstants.ADMIN + "\")")
    public ResponseEntity<CategoriaEspecificaDTO> createCategoriaEspecifica(
        @Valid @RequestBody CategoriaEspecificaDTO categoriaEspecificaDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save CategoriaEspecifica : {}", categoriaEspecificaDTO);
        if (categoriaEspecificaDTO.getId() != null) {
            throw new BadRequestAlertException("A new categoriaEspecifica cannot already have an ID", ENTITY_NAME, "idexists");
        }
        categoriaEspecificaDTO = categoriaEspecificaService.save(categoriaEspecificaDTO);
        return ResponseEntity.created(new URI("/api/categoria-especificas/" + categoriaEspecificaDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, categoriaEspecificaDTO.getId().toString()))
            .body(categoriaEspecificaDTO);
    }

    /**
     * {@code PUT  /categoria-especificas/:id} : Updates an existing categoriaEspecifica.
     *
     * @param id the id of the categoriaEspecificaDTO to save.
     * @param categoriaEspecificaDTO the categoriaEspecificaDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated categoriaEspecificaDTO,
     * or with status {@code 400 (Bad Request)} if the categoriaEspecificaDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the categoriaEspecificaDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority(\"" + AuthoritiesConstants.ADMIN + "\")")
    public ResponseEntity<CategoriaEspecificaDTO> updateCategoriaEspecifica(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody CategoriaEspecificaDTO categoriaEspecificaDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update CategoriaEspecifica : {}, {}", id, categoriaEspecificaDTO);
        if (categoriaEspecificaDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, categoriaEspecificaDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!categoriaEspecificaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        categoriaEspecificaDTO = categoriaEspecificaService.update(categoriaEspecificaDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, categoriaEspecificaDTO.getId().toString()))
            .body(categoriaEspecificaDTO);
    }

    /**
     * {@code PATCH  /categoria-especificas/:id} : Partial updates given fields of an existing categoriaEspecifica, field will ignore if it is null
     *
     * @param id the id of the categoriaEspecificaDTO to save.
     * @param categoriaEspecificaDTO the categoriaEspecificaDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated categoriaEspecificaDTO,
     * or with status {@code 400 (Bad Request)} if the categoriaEspecificaDTO is not valid,
     * or with status {@code 404 (Not Found)} if the categoriaEspecificaDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the categoriaEspecificaDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    @PreAuthorize("hasAnyAuthority(\"" + AuthoritiesConstants.ADMIN + "\")")
    public ResponseEntity<CategoriaEspecificaDTO> partialUpdateCategoriaEspecifica(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody CategoriaEspecificaDTO categoriaEspecificaDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update CategoriaEspecifica : {}, {}", id, categoriaEspecificaDTO);
        if (categoriaEspecificaDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, categoriaEspecificaDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!categoriaEspecificaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<CategoriaEspecificaDTO> result = categoriaEspecificaService.partialUpdate(categoriaEspecificaDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, categoriaEspecificaDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /categoria-especificas} : get all the Categoria Especificas.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Categoria Especificas in body.
     */
    @GetMapping("")
    @PreAuthorize("hasAnyAuthority(\"" + AuthoritiesConstants.ADMIN + "\")")
    public ResponseEntity<List<CategoriaEspecificaDTO>> getAllCategoriaEspecificas(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get a page of CategoriaEspecificas");
        Page<CategoriaEspecificaDTO> page;
        if (eagerload) {
            page = categoriaEspecificaService.findAllWithEagerRelationships(pageable);
        } else {
            page = categoriaEspecificaService.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /categoria-especificas/:id} : get the "id" categoriaEspecifica.
     *
     * @param id the id of the categoriaEspecificaDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the categoriaEspecificaDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority(\"" + AuthoritiesConstants.ADMIN + "\")")
    public ResponseEntity<CategoriaEspecificaDTO> getCategoriaEspecifica(@PathVariable("id") Long id) {
        LOG.debug("REST request to get CategoriaEspecifica : {}", id);
        Optional<CategoriaEspecificaDTO> categoriaEspecificaDTO = categoriaEspecificaService.findOne(id);
        return ResponseUtil.wrapOrNotFound(categoriaEspecificaDTO);
    }

    /**
     * {@code DELETE  /categoria-especificas/:id} : delete the "id" categoriaEspecifica.
     *
     * @param id the id of the categoriaEspecificaDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority(\"" + AuthoritiesConstants.ADMIN + "\")")
    public ResponseEntity<Void> deleteCategoriaEspecifica(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete CategoriaEspecifica : {}", id);
        categoriaEspecificaService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }
}
