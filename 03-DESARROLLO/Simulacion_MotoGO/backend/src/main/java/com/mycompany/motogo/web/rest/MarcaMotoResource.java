package com.mycompany.motogo.web.rest;

import com.mycompany.motogo.repository.MarcaMotoRepository;
import com.mycompany.motogo.security.AuthoritiesConstants;
import com.mycompany.motogo.service.MarcaMotoService;
import com.mycompany.motogo.service.dto.MarcaMotoDTO;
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
 * REST controller for managing {@link com.mycompany.motogo.domain.MarcaMoto}.
 */
@RestController
@RequestMapping("/api/marca-motos")
public class MarcaMotoResource {

    private static final Logger LOG = LoggerFactory.getLogger(MarcaMotoResource.class);

    private static final String ENTITY_NAME = "marcaMoto";

    @Value("${jhipster.clientApp.name:motoGO}")
    private String applicationName;

    private final MarcaMotoService marcaMotoService;

    private final MarcaMotoRepository marcaMotoRepository;

    public MarcaMotoResource(MarcaMotoService marcaMotoService, MarcaMotoRepository marcaMotoRepository) {
        this.marcaMotoService = marcaMotoService;
        this.marcaMotoRepository = marcaMotoRepository;
    }

    /**
     * {@code POST  /marca-motos} : Create a new marcaMoto.
     *
     * @param marcaMotoDTO the marcaMotoDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new marcaMotoDTO, or with status {@code 400 (Bad Request)} if the marcaMoto already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    @PreAuthorize("hasAnyAuthority(\"" + AuthoritiesConstants.ADMIN + "\" , \"" + AuthoritiesConstants.TIENDA + "\")")
    public ResponseEntity<MarcaMotoDTO> createMarcaMoto(@Valid @RequestBody MarcaMotoDTO marcaMotoDTO) throws URISyntaxException {
        LOG.debug("REST request to save MarcaMoto : {}", marcaMotoDTO);
        if (marcaMotoDTO.getId() != null) {
            throw new BadRequestAlertException("A new marcaMoto cannot already have an ID", ENTITY_NAME, "idexists");
        }
        marcaMotoDTO = marcaMotoService.save(marcaMotoDTO);
        return ResponseEntity.created(new URI("/api/marca-motos/" + marcaMotoDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, marcaMotoDTO.getId().toString()))
            .body(marcaMotoDTO);
    }

    /**
     * {@code PUT  /marca-motos/:id} : Updates an existing marcaMoto.
     *
     * @param id the id of the marcaMotoDTO to save.
     * @param marcaMotoDTO the marcaMotoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated marcaMotoDTO,
     * or with status {@code 400 (Bad Request)} if the marcaMotoDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the marcaMotoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority(\"" + AuthoritiesConstants.ADMIN + "\" , \"" + AuthoritiesConstants.TIENDA + "\")")
    public ResponseEntity<MarcaMotoDTO> updateMarcaMoto(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody MarcaMotoDTO marcaMotoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update MarcaMoto : {}, {}", id, marcaMotoDTO);
        if (marcaMotoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, marcaMotoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!marcaMotoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        marcaMotoDTO = marcaMotoService.update(marcaMotoDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, marcaMotoDTO.getId().toString()))
            .body(marcaMotoDTO);
    }

    /**
     * {@code PATCH  /marca-motos/:id} : Partial updates given fields of an existing marcaMoto, field will ignore if it is null
     *
     * @param id the id of the marcaMotoDTO to save.
     * @param marcaMotoDTO the marcaMotoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated marcaMotoDTO,
     * or with status {@code 400 (Bad Request)} if the marcaMotoDTO is not valid,
     * or with status {@code 404 (Not Found)} if the marcaMotoDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the marcaMotoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    @PreAuthorize("hasAnyAuthority(\"" + AuthoritiesConstants.ADMIN + "\" , \"" + AuthoritiesConstants.TIENDA + "\")")
    public ResponseEntity<MarcaMotoDTO> partialUpdateMarcaMoto(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody MarcaMotoDTO marcaMotoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update MarcaMoto : {}, {}", id, marcaMotoDTO);
        if (marcaMotoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, marcaMotoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!marcaMotoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MarcaMotoDTO> result = marcaMotoService.partialUpdate(marcaMotoDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, marcaMotoDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /marca-motos} : get all the Marca Motos.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Marca Motos in body.
     */
    @GetMapping("")
    @PreAuthorize("hasAnyAuthority(\"" + AuthoritiesConstants.ADMIN + "\" , \"" + AuthoritiesConstants.TIENDA + "\" , \"" + AuthoritiesConstants.USER + "\")")
    public ResponseEntity<List<MarcaMotoDTO>> getAllMarcaMotos(@org.springdoc.core.annotations.ParameterObject Pageable pageable) {
        LOG.debug("REST request to get a page of MarcaMotos");
        Page<MarcaMotoDTO> page = marcaMotoService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /marca-motos/:id} : get the "id" marcaMoto.
     *
     * @param id the id of the marcaMotoDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the marcaMotoDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority(\"" + AuthoritiesConstants.ADMIN + "\" , \"" + AuthoritiesConstants.TIENDA + "\" , \"" + AuthoritiesConstants.USER + "\")")
    public ResponseEntity<MarcaMotoDTO> getMarcaMoto(@PathVariable("id") Long id) {
        LOG.debug("REST request to get MarcaMoto : {}", id);
        Optional<MarcaMotoDTO> marcaMotoDTO = marcaMotoService.findOne(id);
        return ResponseUtil.wrapOrNotFound(marcaMotoDTO);
    }

    /**
     * {@code DELETE  /marca-motos/:id} : delete the "id" marcaMoto.
     *
     * @param id the id of the marcaMotoDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority(\"" + AuthoritiesConstants.ADMIN + "\" , \"" + AuthoritiesConstants.TIENDA + "\")")
    public ResponseEntity<Void> deleteMarcaMoto(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete MarcaMoto : {}", id);
        marcaMotoService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }
}
