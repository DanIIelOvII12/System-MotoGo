package com.mycompany.motogo.web.rest;

import com.mycompany.motogo.repository.CompatibilidadProductoRepository;
import com.mycompany.motogo.service.CompatibilidadProductoService;
import com.mycompany.motogo.service.dto.CompatibilidadProductoDTO;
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
 * REST controller for managing {@link com.mycompany.motogo.domain.CompatibilidadProducto}.
 */
@RestController
@RequestMapping("/api/compatibilidad-productos")
public class CompatibilidadProductoResource {

    private static final Logger LOG = LoggerFactory.getLogger(CompatibilidadProductoResource.class);

    private static final String ENTITY_NAME = "compatibilidadProducto";

    @Value("${jhipster.clientApp.name:motoGO}")
    private String applicationName;

    private final CompatibilidadProductoService compatibilidadProductoService;

    private final CompatibilidadProductoRepository compatibilidadProductoRepository;

    public CompatibilidadProductoResource(
        CompatibilidadProductoService compatibilidadProductoService,
        CompatibilidadProductoRepository compatibilidadProductoRepository
    ) {
        this.compatibilidadProductoService = compatibilidadProductoService;
        this.compatibilidadProductoRepository = compatibilidadProductoRepository;
    }

    /**
     * {@code POST  /compatibilidad-productos} : Create a new compatibilidadProducto.
     *
     * @param compatibilidadProductoDTO the compatibilidadProductoDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new compatibilidadProductoDTO, or with status {@code 400 (Bad Request)} if the compatibilidadProducto already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<CompatibilidadProductoDTO> createCompatibilidadProducto(
        @Valid @RequestBody CompatibilidadProductoDTO compatibilidadProductoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save CompatibilidadProducto : {}", compatibilidadProductoDTO);
        if (compatibilidadProductoDTO.getId() != null) {
            throw new BadRequestAlertException("A new compatibilidadProducto cannot already have an ID", ENTITY_NAME, "idexists");
        }
        compatibilidadProductoDTO = compatibilidadProductoService.save(compatibilidadProductoDTO);
        return ResponseEntity.created(new URI("/api/compatibilidad-productos/" + compatibilidadProductoDTO.getId()))
            .headers(
                HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, compatibilidadProductoDTO.getId().toString())
            )
            .body(compatibilidadProductoDTO);
    }

    /**
     * {@code PUT  /compatibilidad-productos/:id} : Updates an existing compatibilidadProducto.
     *
     * @param id the id of the compatibilidadProductoDTO to save.
     * @param compatibilidadProductoDTO the compatibilidadProductoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated compatibilidadProductoDTO,
     * or with status {@code 400 (Bad Request)} if the compatibilidadProductoDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the compatibilidadProductoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<CompatibilidadProductoDTO> updateCompatibilidadProducto(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody CompatibilidadProductoDTO compatibilidadProductoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update CompatibilidadProducto : {}, {}", id, compatibilidadProductoDTO);
        if (compatibilidadProductoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, compatibilidadProductoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!compatibilidadProductoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        compatibilidadProductoDTO = compatibilidadProductoService.update(compatibilidadProductoDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, compatibilidadProductoDTO.getId().toString()))
            .body(compatibilidadProductoDTO);
    }

    /**
     * {@code PATCH  /compatibilidad-productos/:id} : Partial updates given fields of an existing compatibilidadProducto, field will ignore if it is null
     *
     * @param id the id of the compatibilidadProductoDTO to save.
     * @param compatibilidadProductoDTO the compatibilidadProductoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated compatibilidadProductoDTO,
     * or with status {@code 400 (Bad Request)} if the compatibilidadProductoDTO is not valid,
     * or with status {@code 404 (Not Found)} if the compatibilidadProductoDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the compatibilidadProductoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<CompatibilidadProductoDTO> partialUpdateCompatibilidadProducto(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody CompatibilidadProductoDTO compatibilidadProductoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update CompatibilidadProducto : {}, {}", id, compatibilidadProductoDTO);
        if (compatibilidadProductoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, compatibilidadProductoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!compatibilidadProductoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<CompatibilidadProductoDTO> result = compatibilidadProductoService.partialUpdate(compatibilidadProductoDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, compatibilidadProductoDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /compatibilidad-productos} : get all the Compatibilidad Productos.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Compatibilidad Productos in body.
     */
    @GetMapping("")
    public ResponseEntity<List<CompatibilidadProductoDTO>> getAllCompatibilidadProductos(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get a page of CompatibilidadProductos");
        Page<CompatibilidadProductoDTO> page = compatibilidadProductoService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /compatibilidad-productos/:id} : get the "id" compatibilidadProducto.
     *
     * @param id the id of the compatibilidadProductoDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the compatibilidadProductoDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<CompatibilidadProductoDTO> getCompatibilidadProducto(@PathVariable("id") Long id) {
        LOG.debug("REST request to get CompatibilidadProducto : {}", id);
        Optional<CompatibilidadProductoDTO> compatibilidadProductoDTO = compatibilidadProductoService.findOne(id);
        return ResponseUtil.wrapOrNotFound(compatibilidadProductoDTO);
    }

    /**
     * {@code DELETE  /compatibilidad-productos/:id} : delete the "id" compatibilidadProducto.
     *
     * @param id the id of the compatibilidadProductoDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCompatibilidadProducto(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete CompatibilidadProducto : {}", id);
        compatibilidadProductoService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }
}
