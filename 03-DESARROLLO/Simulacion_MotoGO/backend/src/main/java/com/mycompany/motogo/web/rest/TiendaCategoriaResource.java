package com.mycompany.motogo.web.rest;

import com.mycompany.motogo.repository.TiendaCategoriaRepository;
import com.mycompany.motogo.service.TiendaCategoriaService;
import com.mycompany.motogo.service.dto.TiendaCategoriaDTO;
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
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.mycompany.motogo.domain.TiendaCategoria}.
 */
@RestController
@RequestMapping("/api/tienda-categorias")
public class TiendaCategoriaResource {

    private static final Logger LOG = LoggerFactory.getLogger(TiendaCategoriaResource.class);

    private static final String ENTITY_NAME = "tiendaCategoria";

    @Value("${jhipster.clientApp.name:motoGO}")
    private String applicationName;

    private final TiendaCategoriaService tiendaCategoriaService;

    private final TiendaCategoriaRepository tiendaCategoriaRepository;

    public TiendaCategoriaResource(TiendaCategoriaService tiendaCategoriaService, TiendaCategoriaRepository tiendaCategoriaRepository) {
        this.tiendaCategoriaService = tiendaCategoriaService;
        this.tiendaCategoriaRepository = tiendaCategoriaRepository;
    }

    /**
     * {@code POST  /tienda-categorias} : Create a new tiendaCategoria.
     *
     * @param tiendaCategoriaDTO the tiendaCategoriaDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new tiendaCategoriaDTO, or with status {@code 400 (Bad Request)} if the tiendaCategoria already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<TiendaCategoriaDTO> createTiendaCategoria(@Valid @RequestBody TiendaCategoriaDTO tiendaCategoriaDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save TiendaCategoria : {}", tiendaCategoriaDTO);
        if (tiendaCategoriaDTO.getId() != null) {
            throw new BadRequestAlertException("A new tiendaCategoria cannot already have an ID", ENTITY_NAME, "idexists");
        }
        tiendaCategoriaDTO = tiendaCategoriaService.save(tiendaCategoriaDTO);
        return ResponseEntity.created(new URI("/api/tienda-categorias/" + tiendaCategoriaDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, tiendaCategoriaDTO.getId().toString()))
            .body(tiendaCategoriaDTO);
    }

    /**
     * {@code PUT  /tienda-categorias/:id} : Updates an existing tiendaCategoria.
     *
     * @param id the id of the tiendaCategoriaDTO to save.
     * @param tiendaCategoriaDTO the tiendaCategoriaDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated tiendaCategoriaDTO,
     * or with status {@code 400 (Bad Request)} if the tiendaCategoriaDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the tiendaCategoriaDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<TiendaCategoriaDTO> updateTiendaCategoria(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody TiendaCategoriaDTO tiendaCategoriaDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update TiendaCategoria : {}, {}", id, tiendaCategoriaDTO);
        if (tiendaCategoriaDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, tiendaCategoriaDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!tiendaCategoriaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        tiendaCategoriaDTO = tiendaCategoriaService.update(tiendaCategoriaDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, tiendaCategoriaDTO.getId().toString()))
            .body(tiendaCategoriaDTO);
    }

    /**
     * {@code PATCH  /tienda-categorias/:id} : Partial updates given fields of an existing tiendaCategoria, field will ignore if it is null
     *
     * @param id the id of the tiendaCategoriaDTO to save.
     * @param tiendaCategoriaDTO the tiendaCategoriaDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated tiendaCategoriaDTO,
     * or with status {@code 400 (Bad Request)} if the tiendaCategoriaDTO is not valid,
     * or with status {@code 404 (Not Found)} if the tiendaCategoriaDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the tiendaCategoriaDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<TiendaCategoriaDTO> partialUpdateTiendaCategoria(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody TiendaCategoriaDTO tiendaCategoriaDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update TiendaCategoria : {}, {}", id, tiendaCategoriaDTO);
        if (tiendaCategoriaDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, tiendaCategoriaDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!tiendaCategoriaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TiendaCategoriaDTO> result = tiendaCategoriaService.partialUpdate(tiendaCategoriaDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, tiendaCategoriaDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /tienda-categorias} : get all the Tienda Categorias.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Tienda Categorias in body.
     */
    @GetMapping("")
    public ResponseEntity<List<TiendaCategoriaDTO>> getAllTiendaCategorias(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get a page of TiendaCategorias");
        Page<TiendaCategoriaDTO> page = tiendaCategoriaService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /tienda-categorias/:id} : get the "id" tiendaCategoria.
     *
     * @param id the id of the tiendaCategoriaDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the tiendaCategoriaDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<TiendaCategoriaDTO> getTiendaCategoria(@PathVariable("id") Long id) {
        LOG.debug("REST request to get TiendaCategoria : {}", id);
        Optional<TiendaCategoriaDTO> tiendaCategoriaDTO = tiendaCategoriaService.findOne(id);
        return ResponseUtil.wrapOrNotFound(tiendaCategoriaDTO);
    }

    /**
     * {@code DELETE  /tienda-categorias/:id} : delete the "id" tiendaCategoria.
     *
     * @param id the id of the tiendaCategoriaDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTiendaCategoria(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete TiendaCategoria : {}", id);
        tiendaCategoriaService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }
}
