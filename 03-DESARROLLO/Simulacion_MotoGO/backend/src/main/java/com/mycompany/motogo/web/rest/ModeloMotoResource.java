package com.mycompany.motogo.web.rest;

import com.mycompany.motogo.repository.ModeloMotoRepository;
import com.mycompany.motogo.security.AuthoritiesConstants;
import com.mycompany.motogo.service.ModeloMotoService;
import com.mycompany.motogo.service.dto.ModeloMotoDTO;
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
 * REST controller for managing {@link com.mycompany.motogo.domain.ModeloMoto}.
 */
@RestController
@RequestMapping("/api/modelo-motos")
public class ModeloMotoResource {

    private static final Logger LOG = LoggerFactory.getLogger(ModeloMotoResource.class);

    private static final String ENTITY_NAME = "modeloMoto";

    @Value("${jhipster.clientApp.name:motoGO}")
    private String applicationName;

    private final ModeloMotoService modeloMotoService;

    private final ModeloMotoRepository modeloMotoRepository;

    public ModeloMotoResource(ModeloMotoService modeloMotoService, ModeloMotoRepository modeloMotoRepository) {
        this.modeloMotoService = modeloMotoService;
        this.modeloMotoRepository = modeloMotoRepository;
    }

    /**
     * {@code POST  /modelo-motos} : Create a new modeloMoto.
     *
     * @param modeloMotoDTO the modeloMotoDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new modeloMotoDTO, or with status {@code 400 (Bad Request)} if the modeloMoto already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    @PreAuthorize("hasAnyAuthority(\"" + AuthoritiesConstants.ADMIN + "\" , \"" + AuthoritiesConstants.TIENDA + "\")")
    public ResponseEntity<ModeloMotoDTO> createModeloMoto(@Valid @RequestBody ModeloMotoDTO modeloMotoDTO) throws URISyntaxException {
        LOG.debug("REST request to save ModeloMoto : {}", modeloMotoDTO);
        if (modeloMotoDTO.getId() != null) {
            throw new BadRequestAlertException("A new modeloMoto cannot already have an ID", ENTITY_NAME, "idexists");
        }
        modeloMotoDTO = modeloMotoService.save(modeloMotoDTO);
        return ResponseEntity.created(new URI("/api/modelo-motos/" + modeloMotoDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, modeloMotoDTO.getId().toString()))
            .body(modeloMotoDTO);
    }

    /**
     * {@code PUT  /modelo-motos/:id} : Updates an existing modeloMoto.
     *
     * @param id the id of the modeloMotoDTO to save.
     * @param modeloMotoDTO the modeloMotoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated modeloMotoDTO,
     * or with status {@code 400 (Bad Request)} if the modeloMotoDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the modeloMotoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority(\"" + AuthoritiesConstants.ADMIN + "\" , \"" + AuthoritiesConstants.TIENDA + "\")")
    public ResponseEntity<ModeloMotoDTO> updateModeloMoto(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody ModeloMotoDTO modeloMotoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ModeloMoto : {}, {}", id, modeloMotoDTO);
        if (modeloMotoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, modeloMotoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!modeloMotoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        modeloMotoDTO = modeloMotoService.update(modeloMotoDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, modeloMotoDTO.getId().toString()))
            .body(modeloMotoDTO);
    }

    /**
     * {@code PATCH  /modelo-motos/:id} : Partial updates given fields of an existing modeloMoto, field will ignore if it is null
     *
     * @param id the id of the modeloMotoDTO to save.
     * @param modeloMotoDTO the modeloMotoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated modeloMotoDTO,
     * or with status {@code 400 (Bad Request)} if the modeloMotoDTO is not valid,
     * or with status {@code 404 (Not Found)} if the modeloMotoDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the modeloMotoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    @PreAuthorize("hasAnyAuthority(\"" + AuthoritiesConstants.ADMIN + "\" , \"" + AuthoritiesConstants.TIENDA + "\")")
    public ResponseEntity<ModeloMotoDTO> partialUpdateModeloMoto(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody ModeloMotoDTO modeloMotoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update ModeloMoto : {}, {}", id, modeloMotoDTO);
        if (modeloMotoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, modeloMotoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!modeloMotoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ModeloMotoDTO> result = modeloMotoService.partialUpdate(modeloMotoDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, modeloMotoDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /modelo-motos} : get all the Modelo Motos.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Modelo Motos in body.
     */
    @GetMapping("")
    @PreAuthorize("hasAnyAuthority(\"" + AuthoritiesConstants.ADMIN + "\" , \"" + AuthoritiesConstants.TIENDA + "\" , \"" + AuthoritiesConstants.USER + "\")")
    public ResponseEntity<List<ModeloMotoDTO>> getAllModeloMotos(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get a page of ModeloMotos");
        Page<ModeloMotoDTO> page;
        if (eagerload) {
            page = modeloMotoService.findAllWithEagerRelationships(pageable);
        } else {
            page = modeloMotoService.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /modelo-motos/:id} : get the "id" modeloMoto.
     *
     * @param id the id of the modeloMotoDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the modeloMotoDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority(\"" + AuthoritiesConstants.ADMIN + "\" , \"" + AuthoritiesConstants.TIENDA + "\" , \"" + AuthoritiesConstants.USER + "\")")
    public ResponseEntity<ModeloMotoDTO> getModeloMoto(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ModeloMoto : {}", id);
        Optional<ModeloMotoDTO> modeloMotoDTO = modeloMotoService.findOne(id);
        return ResponseUtil.wrapOrNotFound(modeloMotoDTO);
    }

    /**
     * {@code DELETE  /modelo-motos/:id} : delete the "id" modeloMoto.
     *
     * @param id the id of the modeloMotoDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority(\"" + AuthoritiesConstants.ADMIN + "\" , \"" + AuthoritiesConstants.TIENDA + "\")")
    public ResponseEntity<Void> deleteModeloMoto(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ModeloMoto : {}", id);
        modeloMotoService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }
}
