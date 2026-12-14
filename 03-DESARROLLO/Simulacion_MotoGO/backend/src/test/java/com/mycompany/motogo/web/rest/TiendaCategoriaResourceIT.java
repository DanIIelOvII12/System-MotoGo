package com.mycompany.motogo.web.rest;

import static com.mycompany.motogo.domain.TiendaCategoriaAsserts.*;
import static com.mycompany.motogo.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.motogo.IntegrationTest;
import com.mycompany.motogo.domain.CategoriaProducto;
import com.mycompany.motogo.domain.Tienda;
import com.mycompany.motogo.domain.TiendaCategoria;
import com.mycompany.motogo.repository.TiendaCategoriaRepository;
import com.mycompany.motogo.service.dto.TiendaCategoriaDTO;
import com.mycompany.motogo.service.mapper.TiendaCategoriaMapper;
import jakarta.persistence.EntityManager;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link TiendaCategoriaResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class TiendaCategoriaResourceIT {

    private static final String ENTITY_API_URL = "/api/tienda-categorias";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TiendaCategoriaRepository tiendaCategoriaRepository;

    @Autowired
    private TiendaCategoriaMapper tiendaCategoriaMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTiendaCategoriaMockMvc;

    private TiendaCategoria tiendaCategoria;

    private TiendaCategoria insertedTiendaCategoria;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TiendaCategoria createEntity(EntityManager em) {
        TiendaCategoria tiendaCategoria = new TiendaCategoria();
        // Add required entity
        Tienda tienda;
        if (TestUtil.findAll(em, Tienda.class).isEmpty()) {
            tienda = TiendaResourceIT.createEntity(em);
            em.persist(tienda);
            em.flush();
        } else {
            tienda = TestUtil.findAll(em, Tienda.class).getFirst();
        }
        tiendaCategoria.setTienda(tienda);
        // Add required entity
        CategoriaProducto categoriaProducto;
        if (TestUtil.findAll(em, CategoriaProducto.class).isEmpty()) {
            categoriaProducto = CategoriaProductoResourceIT.createEntity();
            em.persist(categoriaProducto);
            em.flush();
        } else {
            categoriaProducto = TestUtil.findAll(em, CategoriaProducto.class).getFirst();
        }
        tiendaCategoria.setCategoriaProducto(categoriaProducto);
        return tiendaCategoria;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TiendaCategoria createUpdatedEntity(EntityManager em) {
        TiendaCategoria updatedTiendaCategoria = new TiendaCategoria();
        // Add required entity
        Tienda tienda;
        if (TestUtil.findAll(em, Tienda.class).isEmpty()) {
            tienda = TiendaResourceIT.createUpdatedEntity(em);
            em.persist(tienda);
            em.flush();
        } else {
            tienda = TestUtil.findAll(em, Tienda.class).getFirst();
        }
        updatedTiendaCategoria.setTienda(tienda);
        // Add required entity
        CategoriaProducto categoriaProducto;
        if (TestUtil.findAll(em, CategoriaProducto.class).isEmpty()) {
            categoriaProducto = CategoriaProductoResourceIT.createUpdatedEntity();
            em.persist(categoriaProducto);
            em.flush();
        } else {
            categoriaProducto = TestUtil.findAll(em, CategoriaProducto.class).getFirst();
        }
        updatedTiendaCategoria.setCategoriaProducto(categoriaProducto);
        return updatedTiendaCategoria;
    }

    @BeforeEach
    void initTest() {
        tiendaCategoria = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedTiendaCategoria != null) {
            tiendaCategoriaRepository.delete(insertedTiendaCategoria);
            insertedTiendaCategoria = null;
        }
    }

    @Test
    @Transactional
    void createTiendaCategoria() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the TiendaCategoria
        TiendaCategoriaDTO tiendaCategoriaDTO = tiendaCategoriaMapper.toDto(tiendaCategoria);
        var returnedTiendaCategoriaDTO = om.readValue(
            restTiendaCategoriaMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tiendaCategoriaDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TiendaCategoriaDTO.class
        );

        // Validate the TiendaCategoria in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedTiendaCategoria = tiendaCategoriaMapper.toEntity(returnedTiendaCategoriaDTO);
        assertTiendaCategoriaUpdatableFieldsEquals(returnedTiendaCategoria, getPersistedTiendaCategoria(returnedTiendaCategoria));

        insertedTiendaCategoria = returnedTiendaCategoria;
    }

    @Test
    @Transactional
    void createTiendaCategoriaWithExistingId() throws Exception {
        // Create the TiendaCategoria with an existing ID
        tiendaCategoria.setId(1L);
        TiendaCategoriaDTO tiendaCategoriaDTO = tiendaCategoriaMapper.toDto(tiendaCategoria);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTiendaCategoriaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tiendaCategoriaDTO)))
            .andExpect(status().isBadRequest());

        // Validate the TiendaCategoria in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllTiendaCategorias() throws Exception {
        // Initialize the database
        insertedTiendaCategoria = tiendaCategoriaRepository.saveAndFlush(tiendaCategoria);

        // Get all the tiendaCategoriaList
        restTiendaCategoriaMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(tiendaCategoria.getId().intValue())));
    }

    @Test
    @Transactional
    void getTiendaCategoria() throws Exception {
        // Initialize the database
        insertedTiendaCategoria = tiendaCategoriaRepository.saveAndFlush(tiendaCategoria);

        // Get the tiendaCategoria
        restTiendaCategoriaMockMvc
            .perform(get(ENTITY_API_URL_ID, tiendaCategoria.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(tiendaCategoria.getId().intValue()));
    }

    @Test
    @Transactional
    void getNonExistingTiendaCategoria() throws Exception {
        // Get the tiendaCategoria
        restTiendaCategoriaMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTiendaCategoria() throws Exception {
        // Initialize the database
        insertedTiendaCategoria = tiendaCategoriaRepository.saveAndFlush(tiendaCategoria);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tiendaCategoria
        TiendaCategoria updatedTiendaCategoria = tiendaCategoriaRepository.findById(tiendaCategoria.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTiendaCategoria are not directly saved in db
        em.detach(updatedTiendaCategoria);
        TiendaCategoriaDTO tiendaCategoriaDTO = tiendaCategoriaMapper.toDto(updatedTiendaCategoria);

        restTiendaCategoriaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, tiendaCategoriaDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tiendaCategoriaDTO))
            )
            .andExpect(status().isOk());

        // Validate the TiendaCategoria in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTiendaCategoriaToMatchAllProperties(updatedTiendaCategoria);
    }

    @Test
    @Transactional
    void putNonExistingTiendaCategoria() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tiendaCategoria.setId(longCount.incrementAndGet());

        // Create the TiendaCategoria
        TiendaCategoriaDTO tiendaCategoriaDTO = tiendaCategoriaMapper.toDto(tiendaCategoria);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTiendaCategoriaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, tiendaCategoriaDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tiendaCategoriaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TiendaCategoria in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTiendaCategoria() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tiendaCategoria.setId(longCount.incrementAndGet());

        // Create the TiendaCategoria
        TiendaCategoriaDTO tiendaCategoriaDTO = tiendaCategoriaMapper.toDto(tiendaCategoria);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTiendaCategoriaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tiendaCategoriaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TiendaCategoria in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTiendaCategoria() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tiendaCategoria.setId(longCount.incrementAndGet());

        // Create the TiendaCategoria
        TiendaCategoriaDTO tiendaCategoriaDTO = tiendaCategoriaMapper.toDto(tiendaCategoria);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTiendaCategoriaMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tiendaCategoriaDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TiendaCategoria in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTiendaCategoriaWithPatch() throws Exception {
        // Initialize the database
        insertedTiendaCategoria = tiendaCategoriaRepository.saveAndFlush(tiendaCategoria);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tiendaCategoria using partial update
        TiendaCategoria partialUpdatedTiendaCategoria = new TiendaCategoria();
        partialUpdatedTiendaCategoria.setId(tiendaCategoria.getId());

        restTiendaCategoriaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTiendaCategoria.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTiendaCategoria))
            )
            .andExpect(status().isOk());

        // Validate the TiendaCategoria in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTiendaCategoriaUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedTiendaCategoria, tiendaCategoria),
            getPersistedTiendaCategoria(tiendaCategoria)
        );
    }

    @Test
    @Transactional
    void fullUpdateTiendaCategoriaWithPatch() throws Exception {
        // Initialize the database
        insertedTiendaCategoria = tiendaCategoriaRepository.saveAndFlush(tiendaCategoria);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tiendaCategoria using partial update
        TiendaCategoria partialUpdatedTiendaCategoria = new TiendaCategoria();
        partialUpdatedTiendaCategoria.setId(tiendaCategoria.getId());

        restTiendaCategoriaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTiendaCategoria.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTiendaCategoria))
            )
            .andExpect(status().isOk());

        // Validate the TiendaCategoria in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTiendaCategoriaUpdatableFieldsEquals(
            partialUpdatedTiendaCategoria,
            getPersistedTiendaCategoria(partialUpdatedTiendaCategoria)
        );
    }

    @Test
    @Transactional
    void patchNonExistingTiendaCategoria() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tiendaCategoria.setId(longCount.incrementAndGet());

        // Create the TiendaCategoria
        TiendaCategoriaDTO tiendaCategoriaDTO = tiendaCategoriaMapper.toDto(tiendaCategoria);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTiendaCategoriaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, tiendaCategoriaDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(tiendaCategoriaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TiendaCategoria in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTiendaCategoria() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tiendaCategoria.setId(longCount.incrementAndGet());

        // Create the TiendaCategoria
        TiendaCategoriaDTO tiendaCategoriaDTO = tiendaCategoriaMapper.toDto(tiendaCategoria);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTiendaCategoriaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(tiendaCategoriaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TiendaCategoria in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTiendaCategoria() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tiendaCategoria.setId(longCount.incrementAndGet());

        // Create the TiendaCategoria
        TiendaCategoriaDTO tiendaCategoriaDTO = tiendaCategoriaMapper.toDto(tiendaCategoria);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTiendaCategoriaMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(tiendaCategoriaDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TiendaCategoria in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTiendaCategoria() throws Exception {
        // Initialize the database
        insertedTiendaCategoria = tiendaCategoriaRepository.saveAndFlush(tiendaCategoria);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the tiendaCategoria
        restTiendaCategoriaMockMvc
            .perform(delete(ENTITY_API_URL_ID, tiendaCategoria.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return tiendaCategoriaRepository.count();
    }

    protected void assertIncrementedRepositoryCount(long countBefore) {
        assertThat(countBefore + 1).isEqualTo(getRepositoryCount());
    }

    protected void assertDecrementedRepositoryCount(long countBefore) {
        assertThat(countBefore - 1).isEqualTo(getRepositoryCount());
    }

    protected void assertSameRepositoryCount(long countBefore) {
        assertThat(countBefore).isEqualTo(getRepositoryCount());
    }

    protected TiendaCategoria getPersistedTiendaCategoria(TiendaCategoria tiendaCategoria) {
        return tiendaCategoriaRepository.findById(tiendaCategoria.getId()).orElseThrow();
    }

    protected void assertPersistedTiendaCategoriaToMatchAllProperties(TiendaCategoria expectedTiendaCategoria) {
        assertTiendaCategoriaAllPropertiesEquals(expectedTiendaCategoria, getPersistedTiendaCategoria(expectedTiendaCategoria));
    }

    protected void assertPersistedTiendaCategoriaToMatchUpdatableProperties(TiendaCategoria expectedTiendaCategoria) {
        assertTiendaCategoriaAllUpdatablePropertiesEquals(expectedTiendaCategoria, getPersistedTiendaCategoria(expectedTiendaCategoria));
    }
}
