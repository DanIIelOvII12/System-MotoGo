package com.mycompany.motogo.web.rest;

import com.mycompany.motogo.repository.CarritoDetalleRepository;
import com.mycompany.motogo.security.AuthoritiesConstants;
import com.mycompany.motogo.service.CarritoDetalleService;
import com.mycompany.motogo.service.dto.CarritoDetalleDTO;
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
 * REST controller for managing {@link com.mycompany.motogo.domain.CarritoDetalle}.
 */
@RestController
@RequestMapping("/api/carrito-detalles")
public class CarritoDetalleResource {

    private static final Logger LOG = LoggerFactory.getLogger(CarritoDetalleResource.class);

    private static final String ENTITY_NAME = "carritoDetalle";

    @Value("${jhipster.clientApp.name:motoGO}")
    private String applicationName;

    private final CarritoDetalleService carritoDetalleService;

    private final CarritoDetalleRepository carritoDetalleRepository;

    public CarritoDetalleResource(CarritoDetalleService carritoDetalleService, CarritoDetalleRepository carritoDetalleRepository) {
        this.carritoDetalleService = carritoDetalleService;
        this.carritoDetalleRepository = carritoDetalleRepository;
    }

    /**
     * {@code POST  /carrito-detalles} : Create a new carritoDetalle.
     *
     * @param carritoDetalleDTO the carritoDetalleDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new carritoDetalleDTO, or with status {@code 400 (Bad Request)} if the carritoDetalle already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    @PreAuthorize("hasAnyAuthority(\"" + AuthoritiesConstants.USER + "\" , \"" + AuthoritiesConstants.ADMIN + "\")")
    public ResponseEntity<CarritoDetalleDTO> createCarritoDetalle(@Valid @RequestBody CarritoDetalleDTO carritoDetalleDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save CarritoDetalle : {}", carritoDetalleDTO);
        if (carritoDetalleDTO.getId() != null) {
            throw new BadRequestAlertException("A new carritoDetalle cannot already have an ID", ENTITY_NAME, "idexists");
        }
        carritoDetalleDTO = carritoDetalleService.save(carritoDetalleDTO);
        return ResponseEntity.created(new URI("/api/carrito-detalles/" + carritoDetalleDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, carritoDetalleDTO.getId().toString()))
            .body(carritoDetalleDTO);
    }

    /**
     * {@code PUT  /carrito-detalles/:id} : Updates an existing carritoDetalle.
     *
     * @param id the id of the carritoDetalleDTO to save.
     * @param carritoDetalleDTO the carritoDetalleDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated carritoDetalleDTO,
     * or with status {@code 400 (Bad Request)} if the carritoDetalleDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the carritoDetalleDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority(\"" + AuthoritiesConstants.USER + "\" , \"" + AuthoritiesConstants.ADMIN + "\")")
    public ResponseEntity<CarritoDetalleDTO> updateCarritoDetalle(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody CarritoDetalleDTO carritoDetalleDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update CarritoDetalle : {}, {}", id, carritoDetalleDTO);
        if (carritoDetalleDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, carritoDetalleDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!carritoDetalleRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        carritoDetalleDTO = carritoDetalleService.update(carritoDetalleDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, carritoDetalleDTO.getId().toString()))
            .body(carritoDetalleDTO);
    }

    /**
     * {@code PATCH  /carrito-detalles/:id} : Partial updates given fields of an existing carritoDetalle, field will ignore if it is null
     *
     * @param id the id of the carritoDetalleDTO to save.
     * @param carritoDetalleDTO the carritoDetalleDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated carritoDetalleDTO,
     * or with status {@code 400 (Bad Request)} if the carritoDetalleDTO is not valid,
     * or with status {@code 404 (Not Found)} if the carritoDetalleDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the carritoDetalleDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    @PreAuthorize("hasAnyAuthority(\"" + AuthoritiesConstants.USER + "\" , \"" + AuthoritiesConstants.ADMIN + "\")")
    public ResponseEntity<CarritoDetalleDTO> partialUpdateCarritoDetalle(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody CarritoDetalleDTO carritoDetalleDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update CarritoDetalle : {}, {}", id, carritoDetalleDTO);
        if (carritoDetalleDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, carritoDetalleDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!carritoDetalleRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<CarritoDetalleDTO> result = carritoDetalleService.partialUpdate(carritoDetalleDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, carritoDetalleDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /carrito-detalles} : get all the Carrito Detalles.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Carrito Detalles in body.
     */
    @GetMapping("")
    @PreAuthorize("hasAnyAuthority(\"" + AuthoritiesConstants.USER + "\" , \"" + AuthoritiesConstants.ADMIN + "\")")
    public ResponseEntity<List<CarritoDetalleDTO>> getAllCarritoDetalles(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get a page of CarritoDetalles");
        Page<CarritoDetalleDTO> page = carritoDetalleService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /carrito-detalles/:id} : get the "id" carritoDetalle.
     *
     * @param id the id of the carritoDetalleDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the carritoDetalleDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority(\"" + AuthoritiesConstants.USER + "\" , \"" + AuthoritiesConstants.ADMIN + "\")")
    public ResponseEntity<CarritoDetalleDTO> getCarritoDetalle(@PathVariable("id") Long id) {
        LOG.debug("REST request to get CarritoDetalle : {}", id);
        Optional<CarritoDetalleDTO> carritoDetalleDTO = carritoDetalleService.findOne(id);
        return ResponseUtil.wrapOrNotFound(carritoDetalleDTO);
    }

    /**
     * {@code DELETE  /carrito-detalles/:id} : delete the "id" carritoDetalle.
     *
     * @param id the id of the carritoDetalleDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority(\"" + AuthoritiesConstants.USER + "\" , \"" + AuthoritiesConstants.ADMIN + "\")")
    public ResponseEntity<Void> deleteCarritoDetalle(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete CarritoDetalle : {}", id);
        carritoDetalleService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }
}
