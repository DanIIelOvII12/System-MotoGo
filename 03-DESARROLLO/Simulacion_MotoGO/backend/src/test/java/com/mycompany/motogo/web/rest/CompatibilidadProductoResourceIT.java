package com.mycompany.motogo.web.rest;

import static com.mycompany.motogo.domain.CompatibilidadProductoAsserts.*;
import static com.mycompany.motogo.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.motogo.IntegrationTest;
import com.mycompany.motogo.domain.CompatibilidadProducto;
import com.mycompany.motogo.domain.ModeloMoto;
import com.mycompany.motogo.domain.Producto;
import com.mycompany.motogo.repository.CompatibilidadProductoRepository;
import com.mycompany.motogo.service.dto.CompatibilidadProductoDTO;
import com.mycompany.motogo.service.mapper.CompatibilidadProductoMapper;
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
 * Integration tests for the {@link CompatibilidadProductoResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class CompatibilidadProductoResourceIT {

    private static final String ENTITY_API_URL = "/api/compatibilidad-productos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private CompatibilidadProductoRepository compatibilidadProductoRepository;

    @Autowired
    private CompatibilidadProductoMapper compatibilidadProductoMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restCompatibilidadProductoMockMvc;

    private CompatibilidadProducto compatibilidadProducto;

    private CompatibilidadProducto insertedCompatibilidadProducto;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static CompatibilidadProducto createEntity(EntityManager em) {
        CompatibilidadProducto compatibilidadProducto = new CompatibilidadProducto();
        // Add required entity
        Producto producto;
        if (TestUtil.findAll(em, Producto.class).isEmpty()) {
            producto = ProductoResourceIT.createEntity(em);
            em.persist(producto);
            em.flush();
        } else {
            producto = TestUtil.findAll(em, Producto.class).getFirst();
        }
        compatibilidadProducto.setProducto(producto);
        // Add required entity
        ModeloMoto modeloMoto;
        if (TestUtil.findAll(em, ModeloMoto.class).isEmpty()) {
            modeloMoto = ModeloMotoResourceIT.createEntity(em);
            em.persist(modeloMoto);
            em.flush();
        } else {
            modeloMoto = TestUtil.findAll(em, ModeloMoto.class).getFirst();
        }
        compatibilidadProducto.setModeloMoto(modeloMoto);
        return compatibilidadProducto;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static CompatibilidadProducto createUpdatedEntity(EntityManager em) {
        CompatibilidadProducto updatedCompatibilidadProducto = new CompatibilidadProducto();
        // Add required entity
        Producto producto;
        if (TestUtil.findAll(em, Producto.class).isEmpty()) {
            producto = ProductoResourceIT.createUpdatedEntity(em);
            em.persist(producto);
            em.flush();
        } else {
            producto = TestUtil.findAll(em, Producto.class).getFirst();
        }
        updatedCompatibilidadProducto.setProducto(producto);
        // Add required entity
        ModeloMoto modeloMoto;
        if (TestUtil.findAll(em, ModeloMoto.class).isEmpty()) {
            modeloMoto = ModeloMotoResourceIT.createUpdatedEntity(em);
            em.persist(modeloMoto);
            em.flush();
        } else {
            modeloMoto = TestUtil.findAll(em, ModeloMoto.class).getFirst();
        }
        updatedCompatibilidadProducto.setModeloMoto(modeloMoto);
        return updatedCompatibilidadProducto;
    }

    @BeforeEach
    void initTest() {
        compatibilidadProducto = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedCompatibilidadProducto != null) {
            compatibilidadProductoRepository.delete(insertedCompatibilidadProducto);
            insertedCompatibilidadProducto = null;
        }
    }

    @Test
    @Transactional
    void createCompatibilidadProducto() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the CompatibilidadProducto
        CompatibilidadProductoDTO compatibilidadProductoDTO = compatibilidadProductoMapper.toDto(compatibilidadProducto);
        var returnedCompatibilidadProductoDTO = om.readValue(
            restCompatibilidadProductoMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(compatibilidadProductoDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            CompatibilidadProductoDTO.class
        );

        // Validate the CompatibilidadProducto in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedCompatibilidadProducto = compatibilidadProductoMapper.toEntity(returnedCompatibilidadProductoDTO);
        assertCompatibilidadProductoUpdatableFieldsEquals(
            returnedCompatibilidadProducto,
            getPersistedCompatibilidadProducto(returnedCompatibilidadProducto)
        );

        insertedCompatibilidadProducto = returnedCompatibilidadProducto;
    }

    @Test
    @Transactional
    void createCompatibilidadProductoWithExistingId() throws Exception {
        // Create the CompatibilidadProducto with an existing ID
        compatibilidadProducto.setId(1L);
        CompatibilidadProductoDTO compatibilidadProductoDTO = compatibilidadProductoMapper.toDto(compatibilidadProducto);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restCompatibilidadProductoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(compatibilidadProductoDTO)))
            .andExpect(status().isBadRequest());

        // Validate the CompatibilidadProducto in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllCompatibilidadProductos() throws Exception {
        // Initialize the database
        insertedCompatibilidadProducto = compatibilidadProductoRepository.saveAndFlush(compatibilidadProducto);

        // Get all the compatibilidadProductoList
        restCompatibilidadProductoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(compatibilidadProducto.getId().intValue())));
    }

    @Test
    @Transactional
    void getCompatibilidadProducto() throws Exception {
        // Initialize the database
        insertedCompatibilidadProducto = compatibilidadProductoRepository.saveAndFlush(compatibilidadProducto);

        // Get the compatibilidadProducto
        restCompatibilidadProductoMockMvc
            .perform(get(ENTITY_API_URL_ID, compatibilidadProducto.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(compatibilidadProducto.getId().intValue()));
    }

    @Test
    @Transactional
    void getNonExistingCompatibilidadProducto() throws Exception {
        // Get the compatibilidadProducto
        restCompatibilidadProductoMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingCompatibilidadProducto() throws Exception {
        // Initialize the database
        insertedCompatibilidadProducto = compatibilidadProductoRepository.saveAndFlush(compatibilidadProducto);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the compatibilidadProducto
        CompatibilidadProducto updatedCompatibilidadProducto = compatibilidadProductoRepository
            .findById(compatibilidadProducto.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedCompatibilidadProducto are not directly saved in db
        em.detach(updatedCompatibilidadProducto);
        CompatibilidadProductoDTO compatibilidadProductoDTO = compatibilidadProductoMapper.toDto(updatedCompatibilidadProducto);

        restCompatibilidadProductoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, compatibilidadProductoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(compatibilidadProductoDTO))
            )
            .andExpect(status().isOk());

        // Validate the CompatibilidadProducto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedCompatibilidadProductoToMatchAllProperties(updatedCompatibilidadProducto);
    }

    @Test
    @Transactional
    void putNonExistingCompatibilidadProducto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        compatibilidadProducto.setId(longCount.incrementAndGet());

        // Create the CompatibilidadProducto
        CompatibilidadProductoDTO compatibilidadProductoDTO = compatibilidadProductoMapper.toDto(compatibilidadProducto);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCompatibilidadProductoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, compatibilidadProductoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(compatibilidadProductoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CompatibilidadProducto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchCompatibilidadProducto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        compatibilidadProducto.setId(longCount.incrementAndGet());

        // Create the CompatibilidadProducto
        CompatibilidadProductoDTO compatibilidadProductoDTO = compatibilidadProductoMapper.toDto(compatibilidadProducto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCompatibilidadProductoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(compatibilidadProductoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CompatibilidadProducto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamCompatibilidadProducto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        compatibilidadProducto.setId(longCount.incrementAndGet());

        // Create the CompatibilidadProducto
        CompatibilidadProductoDTO compatibilidadProductoDTO = compatibilidadProductoMapper.toDto(compatibilidadProducto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCompatibilidadProductoMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(compatibilidadProductoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the CompatibilidadProducto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateCompatibilidadProductoWithPatch() throws Exception {
        // Initialize the database
        insertedCompatibilidadProducto = compatibilidadProductoRepository.saveAndFlush(compatibilidadProducto);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the compatibilidadProducto using partial update
        CompatibilidadProducto partialUpdatedCompatibilidadProducto = new CompatibilidadProducto();
        partialUpdatedCompatibilidadProducto.setId(compatibilidadProducto.getId());

        restCompatibilidadProductoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCompatibilidadProducto.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCompatibilidadProducto))
            )
            .andExpect(status().isOk());

        // Validate the CompatibilidadProducto in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCompatibilidadProductoUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedCompatibilidadProducto, compatibilidadProducto),
            getPersistedCompatibilidadProducto(compatibilidadProducto)
        );
    }

    @Test
    @Transactional
    void fullUpdateCompatibilidadProductoWithPatch() throws Exception {
        // Initialize the database
        insertedCompatibilidadProducto = compatibilidadProductoRepository.saveAndFlush(compatibilidadProducto);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the compatibilidadProducto using partial update
        CompatibilidadProducto partialUpdatedCompatibilidadProducto = new CompatibilidadProducto();
        partialUpdatedCompatibilidadProducto.setId(compatibilidadProducto.getId());

        restCompatibilidadProductoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCompatibilidadProducto.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCompatibilidadProducto))
            )
            .andExpect(status().isOk());

        // Validate the CompatibilidadProducto in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCompatibilidadProductoUpdatableFieldsEquals(
            partialUpdatedCompatibilidadProducto,
            getPersistedCompatibilidadProducto(partialUpdatedCompatibilidadProducto)
        );
    }

    @Test
    @Transactional
    void patchNonExistingCompatibilidadProducto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        compatibilidadProducto.setId(longCount.incrementAndGet());

        // Create the CompatibilidadProducto
        CompatibilidadProductoDTO compatibilidadProductoDTO = compatibilidadProductoMapper.toDto(compatibilidadProducto);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCompatibilidadProductoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, compatibilidadProductoDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(compatibilidadProductoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CompatibilidadProducto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchCompatibilidadProducto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        compatibilidadProducto.setId(longCount.incrementAndGet());

        // Create the CompatibilidadProducto
        CompatibilidadProductoDTO compatibilidadProductoDTO = compatibilidadProductoMapper.toDto(compatibilidadProducto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCompatibilidadProductoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(compatibilidadProductoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CompatibilidadProducto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamCompatibilidadProducto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        compatibilidadProducto.setId(longCount.incrementAndGet());

        // Create the CompatibilidadProducto
        CompatibilidadProductoDTO compatibilidadProductoDTO = compatibilidadProductoMapper.toDto(compatibilidadProducto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCompatibilidadProductoMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(compatibilidadProductoDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the CompatibilidadProducto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteCompatibilidadProducto() throws Exception {
        // Initialize the database
        insertedCompatibilidadProducto = compatibilidadProductoRepository.saveAndFlush(compatibilidadProducto);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the compatibilidadProducto
        restCompatibilidadProductoMockMvc
            .perform(delete(ENTITY_API_URL_ID, compatibilidadProducto.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return compatibilidadProductoRepository.count();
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

    protected CompatibilidadProducto getPersistedCompatibilidadProducto(CompatibilidadProducto compatibilidadProducto) {
        return compatibilidadProductoRepository.findById(compatibilidadProducto.getId()).orElseThrow();
    }

    protected void assertPersistedCompatibilidadProductoToMatchAllProperties(CompatibilidadProducto expectedCompatibilidadProducto) {
        assertCompatibilidadProductoAllPropertiesEquals(
            expectedCompatibilidadProducto,
            getPersistedCompatibilidadProducto(expectedCompatibilidadProducto)
        );
    }

    protected void assertPersistedCompatibilidadProductoToMatchUpdatableProperties(CompatibilidadProducto expectedCompatibilidadProducto) {
        assertCompatibilidadProductoAllUpdatablePropertiesEquals(
            expectedCompatibilidadProducto,
            getPersistedCompatibilidadProducto(expectedCompatibilidadProducto)
        );
    }
}
