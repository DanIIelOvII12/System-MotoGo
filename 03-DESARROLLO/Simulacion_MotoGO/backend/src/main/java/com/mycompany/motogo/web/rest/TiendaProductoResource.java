package com.mycompany.motogo.web.rest;

import com.mycompany.motogo.repository.TiendaProductoRepository;
import com.mycompany.motogo.security.AuthoritiesConstants;
import com.mycompany.motogo.service.TiendaProductoService;
import com.mycompany.motogo.service.dto.TiendaProductoDTO;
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
 * REST controller for managing {@link com.mycompany.motogo.domain.TiendaProducto}.
 */
@RestController
@RequestMapping("/api/tienda-productos")
public class TiendaProductoResource {

    private static final Logger LOG = LoggerFactory.getLogger(TiendaProductoResource.class);

    private static final String ENTITY_NAME = "tiendaProducto";

    @Value("${jhipster.clientApp.name:motoGO}")
    private String applicationName;

    private final TiendaProductoService tiendaProductoService;

    private final TiendaProductoRepository tiendaProductoRepository;

    public TiendaProductoResource(TiendaProductoService tiendaProductoService, TiendaProductoRepository tiendaProductoRepository) {
        this.tiendaProductoService = tiendaProductoService;
        this.tiendaProductoRepository = tiendaProductoRepository;
    }

    /**
     * {@code POST  /tienda-productos} : Create a new tiendaProducto.
     *
     * @param tiendaProductoDTO the tiendaProductoDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new tiendaProductoDTO, or with status {@code 400 (Bad Request)} if the tiendaProducto already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    @PreAuthorize("hasAnyAuthority(\"" + AuthoritiesConstants.ADMIN + "\" , \"" + AuthoritiesConstants.TIENDA + "\")")
    public ResponseEntity<TiendaProductoDTO> createTiendaProducto(@Valid @RequestBody TiendaProductoDTO tiendaProductoDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save TiendaProducto : {}", tiendaProductoDTO);
        if (tiendaProductoDTO.getId() != null) {
            throw new BadRequestAlertException("A new tiendaProducto cannot already have an ID", ENTITY_NAME, "idexists");
        }
        tiendaProductoDTO = tiendaProductoService.save(tiendaProductoDTO);
        return ResponseEntity.created(new URI("/api/tienda-productos/" + tiendaProductoDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, tiendaProductoDTO.getId().toString()))
            .body(tiendaProductoDTO);
    }

    /**
     * {@code PUT  /tienda-productos/:id} : Updates an existing tiendaProducto.
     *
     * @param id the id of the tiendaProductoDTO to save.
     * @param tiendaProductoDTO the tiendaProductoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated tiendaProductoDTO,
     * or with status {@code 400 (Bad Request)} if the tiendaProductoDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the tiendaProductoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority(\"" + AuthoritiesConstants.ADMIN + "\" , \"" + AuthoritiesConstants.TIENDA + "\")")
    public ResponseEntity<TiendaProductoDTO> updateTiendaProducto(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody TiendaProductoDTO tiendaProductoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update TiendaProducto : {}, {}", id, tiendaProductoDTO);
        if (tiendaProductoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, tiendaProductoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!tiendaProductoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        tiendaProductoDTO = tiendaProductoService.update(tiendaProductoDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, tiendaProductoDTO.getId().toString()))
            .body(tiendaProductoDTO);
    }

    /**
     * {@code PATCH  /tienda-productos/:id} : Partial updates given fields of an existing tiendaProducto, field will ignore if it is null
     *
     * @param id the id of the tiendaProductoDTO to save.
     * @param tiendaProductoDTO the tiendaProductoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated tiendaProductoDTO,
     * or with status {@code 400 (Bad Request)} if the tiendaProductoDTO is not valid,
     * or with status {@code 404 (Not Found)} if the tiendaProductoDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the tiendaProductoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    @PreAuthorize("hasAnyAuthority(\"" + AuthoritiesConstants.ADMIN + "\" , \"" + AuthoritiesConstants.TIENDA + "\")")
    public ResponseEntity<TiendaProductoDTO> partialUpdateTiendaProducto(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody TiendaProductoDTO tiendaProductoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update TiendaProducto : {}, {}", id, tiendaProductoDTO);
        if (tiendaProductoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, tiendaProductoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!tiendaProductoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TiendaProductoDTO> result = tiendaProductoService.partialUpdate(tiendaProductoDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, tiendaProductoDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /tienda-productos} : get all the Tienda Productos.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Tienda Productos in body.
     */
    @GetMapping("")
    @PreAuthorize("hasAnyAuthority(\"" + AuthoritiesConstants.ADMIN + "\" , \"" + AuthoritiesConstants.TIENDA + "\" , \"" + AuthoritiesConstants.USER + "\")")
    public ResponseEntity<List<TiendaProductoDTO>> getAllTiendaProductos(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get a page of TiendaProductos");
        Page<TiendaProductoDTO> page;
        if (eagerload) {
            page = tiendaProductoService.findAllWithEagerRelationships(pageable);
        } else {
            page = tiendaProductoService.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /tienda-productos/:id} : get the "id" tiendaProducto.
     *
     * @param id the id of the tiendaProductoDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the tiendaProductoDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority(\"" + AuthoritiesConstants.ADMIN + "\" , \"" + AuthoritiesConstants.TIENDA + "\" , \"" + AuthoritiesConstants.USER + "\")")
    public ResponseEntity<TiendaProductoDTO> getTiendaProducto(@PathVariable("id") Long id) {
        LOG.debug("REST request to get TiendaProducto : {}", id);
        Optional<TiendaProductoDTO> tiendaProductoDTO = tiendaProductoService.findOne(id);
        return ResponseUtil.wrapOrNotFound(tiendaProductoDTO);
    }

    /**
     * {@code DELETE  /tienda-productos/:id} : delete the "id" tiendaProducto.
     *
     * @param id the id of the tiendaProductoDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority(\"" + AuthoritiesConstants.ADMIN + "\" , \"" + AuthoritiesConstants.TIENDA + "\")")
    public ResponseEntity<Void> deleteTiendaProducto(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete TiendaProducto : {}", id);
        tiendaProductoService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }
}
