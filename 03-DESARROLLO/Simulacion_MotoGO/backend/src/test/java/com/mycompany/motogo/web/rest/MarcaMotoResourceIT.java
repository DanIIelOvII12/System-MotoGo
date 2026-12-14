package com.mycompany.motogo.web.rest;

import static com.mycompany.motogo.domain.MarcaMotoAsserts.*;
import static com.mycompany.motogo.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.motogo.IntegrationTest;
import com.mycompany.motogo.domain.MarcaMoto;
import com.mycompany.motogo.repository.MarcaMotoRepository;
import com.mycompany.motogo.service.dto.MarcaMotoDTO;
import com.mycompany.motogo.service.mapper.MarcaMotoMapper;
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
 * Integration tests for the {@link MarcaMotoResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class MarcaMotoResourceIT {

    private static final String DEFAULT_NOMBRE = "AAAAAAAAAA";
    private static final String UPDATED_NOMBRE = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/marca-motos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MarcaMotoRepository marcaMotoRepository;

    @Autowired
    private MarcaMotoMapper marcaMotoMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMarcaMotoMockMvc;

    private MarcaMoto marcaMoto;

    private MarcaMoto insertedMarcaMoto;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MarcaMoto createEntity() {
        return new MarcaMoto().nombre(DEFAULT_NOMBRE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MarcaMoto createUpdatedEntity() {
        return new MarcaMoto().nombre(UPDATED_NOMBRE);
    }

    @BeforeEach
    void initTest() {
        marcaMoto = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedMarcaMoto != null) {
            marcaMotoRepository.delete(insertedMarcaMoto);
            insertedMarcaMoto = null;
        }
    }

    @Test
    @Transactional
    void createMarcaMoto() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MarcaMoto
        MarcaMotoDTO marcaMotoDTO = marcaMotoMapper.toDto(marcaMoto);
        var returnedMarcaMotoDTO = om.readValue(
            restMarcaMotoMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(marcaMotoDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MarcaMotoDTO.class
        );

        // Validate the MarcaMoto in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedMarcaMoto = marcaMotoMapper.toEntity(returnedMarcaMotoDTO);
        assertMarcaMotoUpdatableFieldsEquals(returnedMarcaMoto, getPersistedMarcaMoto(returnedMarcaMoto));

        insertedMarcaMoto = returnedMarcaMoto;
    }

    @Test
    @Transactional
    void createMarcaMotoWithExistingId() throws Exception {
        // Create the MarcaMoto with an existing ID
        marcaMoto.setId(1L);
        MarcaMotoDTO marcaMotoDTO = marcaMotoMapper.toDto(marcaMoto);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMarcaMotoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(marcaMotoDTO)))
            .andExpect(status().isBadRequest());

        // Validate the MarcaMoto in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkNombreIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        marcaMoto.setNombre(null);

        // Create the MarcaMoto, which fails.
        MarcaMotoDTO marcaMotoDTO = marcaMotoMapper.toDto(marcaMoto);

        restMarcaMotoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(marcaMotoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllMarcaMotos() throws Exception {
        // Initialize the database
        insertedMarcaMoto = marcaMotoRepository.saveAndFlush(marcaMoto);

        // Get all the marcaMotoList
        restMarcaMotoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(marcaMoto.getId().intValue())))
            .andExpect(jsonPath("$.[*].nombre").value(hasItem(DEFAULT_NOMBRE)));
    }

    @Test
    @Transactional
    void getMarcaMoto() throws Exception {
        // Initialize the database
        insertedMarcaMoto = marcaMotoRepository.saveAndFlush(marcaMoto);

        // Get the marcaMoto
        restMarcaMotoMockMvc
            .perform(get(ENTITY_API_URL_ID, marcaMoto.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(marcaMoto.getId().intValue()))
            .andExpect(jsonPath("$.nombre").value(DEFAULT_NOMBRE));
    }

    @Test
    @Transactional
    void getNonExistingMarcaMoto() throws Exception {
        // Get the marcaMoto
        restMarcaMotoMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMarcaMoto() throws Exception {
        // Initialize the database
        insertedMarcaMoto = marcaMotoRepository.saveAndFlush(marcaMoto);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the marcaMoto
        MarcaMoto updatedMarcaMoto = marcaMotoRepository.findById(marcaMoto.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedMarcaMoto are not directly saved in db
        em.detach(updatedMarcaMoto);
        updatedMarcaMoto.nombre(UPDATED_NOMBRE);
        MarcaMotoDTO marcaMotoDTO = marcaMotoMapper.toDto(updatedMarcaMoto);

        restMarcaMotoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, marcaMotoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(marcaMotoDTO))
            )
            .andExpect(status().isOk());

        // Validate the MarcaMoto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMarcaMotoToMatchAllProperties(updatedMarcaMoto);
    }

    @Test
    @Transactional
    void putNonExistingMarcaMoto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        marcaMoto.setId(longCount.incrementAndGet());

        // Create the MarcaMoto
        MarcaMotoDTO marcaMotoDTO = marcaMotoMapper.toDto(marcaMoto);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMarcaMotoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, marcaMotoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(marcaMotoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MarcaMoto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMarcaMoto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        marcaMoto.setId(longCount.incrementAndGet());

        // Create the MarcaMoto
        MarcaMotoDTO marcaMotoDTO = marcaMotoMapper.toDto(marcaMoto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMarcaMotoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(marcaMotoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MarcaMoto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMarcaMoto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        marcaMoto.setId(longCount.incrementAndGet());

        // Create the MarcaMoto
        MarcaMotoDTO marcaMotoDTO = marcaMotoMapper.toDto(marcaMoto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMarcaMotoMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(marcaMotoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MarcaMoto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMarcaMotoWithPatch() throws Exception {
        // Initialize the database
        insertedMarcaMoto = marcaMotoRepository.saveAndFlush(marcaMoto);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the marcaMoto using partial update
        MarcaMoto partialUpdatedMarcaMoto = new MarcaMoto();
        partialUpdatedMarcaMoto.setId(marcaMoto.getId());

        restMarcaMotoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMarcaMoto.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMarcaMoto))
            )
            .andExpect(status().isOk());

        // Validate the MarcaMoto in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMarcaMotoUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMarcaMoto, marcaMoto),
            getPersistedMarcaMoto(marcaMoto)
        );
    }

    @Test
    @Transactional
    void fullUpdateMarcaMotoWithPatch() throws Exception {
        // Initialize the database
        insertedMarcaMoto = marcaMotoRepository.saveAndFlush(marcaMoto);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the marcaMoto using partial update
        MarcaMoto partialUpdatedMarcaMoto = new MarcaMoto();
        partialUpdatedMarcaMoto.setId(marcaMoto.getId());

        partialUpdatedMarcaMoto.nombre(UPDATED_NOMBRE);

        restMarcaMotoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMarcaMoto.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMarcaMoto))
            )
            .andExpect(status().isOk());

        // Validate the MarcaMoto in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMarcaMotoUpdatableFieldsEquals(partialUpdatedMarcaMoto, getPersistedMarcaMoto(partialUpdatedMarcaMoto));
    }

    @Test
    @Transactional
    void patchNonExistingMarcaMoto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        marcaMoto.setId(longCount.incrementAndGet());

        // Create the MarcaMoto
        MarcaMotoDTO marcaMotoDTO = marcaMotoMapper.toDto(marcaMoto);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMarcaMotoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, marcaMotoDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(marcaMotoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MarcaMoto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMarcaMoto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        marcaMoto.setId(longCount.incrementAndGet());

        // Create the MarcaMoto
        MarcaMotoDTO marcaMotoDTO = marcaMotoMapper.toDto(marcaMoto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMarcaMotoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(marcaMotoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MarcaMoto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMarcaMoto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        marcaMoto.setId(longCount.incrementAndGet());

        // Create the MarcaMoto
        MarcaMotoDTO marcaMotoDTO = marcaMotoMapper.toDto(marcaMoto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMarcaMotoMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(marcaMotoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MarcaMoto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMarcaMoto() throws Exception {
        // Initialize the database
        insertedMarcaMoto = marcaMotoRepository.saveAndFlush(marcaMoto);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the marcaMoto
        restMarcaMotoMockMvc
            .perform(delete(ENTITY_API_URL_ID, marcaMoto.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return marcaMotoRepository.count();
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

    protected MarcaMoto getPersistedMarcaMoto(MarcaMoto marcaMoto) {
        return marcaMotoRepository.findById(marcaMoto.getId()).orElseThrow();
    }

    protected void assertPersistedMarcaMotoToMatchAllProperties(MarcaMoto expectedMarcaMoto) {
        assertMarcaMotoAllPropertiesEquals(expectedMarcaMoto, getPersistedMarcaMoto(expectedMarcaMoto));
    }

    protected void assertPersistedMarcaMotoToMatchUpdatableProperties(MarcaMoto expectedMarcaMoto) {
        assertMarcaMotoAllUpdatablePropertiesEquals(expectedMarcaMoto, getPersistedMarcaMoto(expectedMarcaMoto));
    }
}
