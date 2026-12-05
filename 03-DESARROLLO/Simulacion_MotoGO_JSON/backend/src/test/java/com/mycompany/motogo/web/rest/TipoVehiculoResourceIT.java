package com.mycompany.motogo.web.rest;

import static com.mycompany.motogo.domain.TipoVehiculoAsserts.*;
import static com.mycompany.motogo.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.motogo.IntegrationTest;
import com.mycompany.motogo.domain.TipoVehiculo;
import com.mycompany.motogo.repository.TipoVehiculoRepository;
import com.mycompany.motogo.service.dto.TipoVehiculoDTO;
import com.mycompany.motogo.service.mapper.TipoVehiculoMapper;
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
 * Integration tests for the {@link TipoVehiculoResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class TipoVehiculoResourceIT {

    private static final String DEFAULT_NOM_VEHICULO = "AAAAAAAAAA";
    private static final String UPDATED_NOM_VEHICULO = "BBBBBBBBBB";

    private static final Boolean DEFAULT_ACTIVO = false;
    private static final Boolean UPDATED_ACTIVO = true;

    private static final String ENTITY_API_URL = "/api/tipo-vehiculos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TipoVehiculoRepository tipoVehiculoRepository;

    @Autowired
    private TipoVehiculoMapper tipoVehiculoMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTipoVehiculoMockMvc;

    private TipoVehiculo tipoVehiculo;

    private TipoVehiculo insertedTipoVehiculo;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TipoVehiculo createEntity() {
        return new TipoVehiculo().nomVehiculo(DEFAULT_NOM_VEHICULO).activo(DEFAULT_ACTIVO);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TipoVehiculo createUpdatedEntity() {
        return new TipoVehiculo().nomVehiculo(UPDATED_NOM_VEHICULO).activo(UPDATED_ACTIVO);
    }

    @BeforeEach
    void initTest() {
        tipoVehiculo = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedTipoVehiculo != null) {
            tipoVehiculoRepository.delete(insertedTipoVehiculo);
            insertedTipoVehiculo = null;
        }
    }

    @Test
    @Transactional
    void createTipoVehiculo() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the TipoVehiculo
        TipoVehiculoDTO tipoVehiculoDTO = tipoVehiculoMapper.toDto(tipoVehiculo);
        var returnedTipoVehiculoDTO = om.readValue(
            restTipoVehiculoMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tipoVehiculoDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TipoVehiculoDTO.class
        );

        // Validate the TipoVehiculo in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedTipoVehiculo = tipoVehiculoMapper.toEntity(returnedTipoVehiculoDTO);
        assertTipoVehiculoUpdatableFieldsEquals(returnedTipoVehiculo, getPersistedTipoVehiculo(returnedTipoVehiculo));

        insertedTipoVehiculo = returnedTipoVehiculo;
    }

    @Test
    @Transactional
    void createTipoVehiculoWithExistingId() throws Exception {
        // Create the TipoVehiculo with an existing ID
        tipoVehiculo.setId(1L);
        TipoVehiculoDTO tipoVehiculoDTO = tipoVehiculoMapper.toDto(tipoVehiculo);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTipoVehiculoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tipoVehiculoDTO)))
            .andExpect(status().isBadRequest());

        // Validate the TipoVehiculo in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkNomVehiculoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tipoVehiculo.setNomVehiculo(null);

        // Create the TipoVehiculo, which fails.
        TipoVehiculoDTO tipoVehiculoDTO = tipoVehiculoMapper.toDto(tipoVehiculo);

        restTipoVehiculoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tipoVehiculoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkActivoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tipoVehiculo.setActivo(null);

        // Create the TipoVehiculo, which fails.
        TipoVehiculoDTO tipoVehiculoDTO = tipoVehiculoMapper.toDto(tipoVehiculo);

        restTipoVehiculoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tipoVehiculoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllTipoVehiculos() throws Exception {
        // Initialize the database
        insertedTipoVehiculo = tipoVehiculoRepository.saveAndFlush(tipoVehiculo);

        // Get all the tipoVehiculoList
        restTipoVehiculoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(tipoVehiculo.getId().intValue())))
            .andExpect(jsonPath("$.[*].nomVehiculo").value(hasItem(DEFAULT_NOM_VEHICULO)))
            .andExpect(jsonPath("$.[*].activo").value(hasItem(DEFAULT_ACTIVO)));
    }

    @Test
    @Transactional
    void getTipoVehiculo() throws Exception {
        // Initialize the database
        insertedTipoVehiculo = tipoVehiculoRepository.saveAndFlush(tipoVehiculo);

        // Get the tipoVehiculo
        restTipoVehiculoMockMvc
            .perform(get(ENTITY_API_URL_ID, tipoVehiculo.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(tipoVehiculo.getId().intValue()))
            .andExpect(jsonPath("$.nomVehiculo").value(DEFAULT_NOM_VEHICULO))
            .andExpect(jsonPath("$.activo").value(DEFAULT_ACTIVO));
    }

    @Test
    @Transactional
    void getNonExistingTipoVehiculo() throws Exception {
        // Get the tipoVehiculo
        restTipoVehiculoMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTipoVehiculo() throws Exception {
        // Initialize the database
        insertedTipoVehiculo = tipoVehiculoRepository.saveAndFlush(tipoVehiculo);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tipoVehiculo
        TipoVehiculo updatedTipoVehiculo = tipoVehiculoRepository.findById(tipoVehiculo.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTipoVehiculo are not directly saved in db
        em.detach(updatedTipoVehiculo);
        updatedTipoVehiculo.nomVehiculo(UPDATED_NOM_VEHICULO).activo(UPDATED_ACTIVO);
        TipoVehiculoDTO tipoVehiculoDTO = tipoVehiculoMapper.toDto(updatedTipoVehiculo);

        restTipoVehiculoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, tipoVehiculoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tipoVehiculoDTO))
            )
            .andExpect(status().isOk());

        // Validate the TipoVehiculo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTipoVehiculoToMatchAllProperties(updatedTipoVehiculo);
    }

    @Test
    @Transactional
    void putNonExistingTipoVehiculo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tipoVehiculo.setId(longCount.incrementAndGet());

        // Create the TipoVehiculo
        TipoVehiculoDTO tipoVehiculoDTO = tipoVehiculoMapper.toDto(tipoVehiculo);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTipoVehiculoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, tipoVehiculoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tipoVehiculoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TipoVehiculo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTipoVehiculo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tipoVehiculo.setId(longCount.incrementAndGet());

        // Create the TipoVehiculo
        TipoVehiculoDTO tipoVehiculoDTO = tipoVehiculoMapper.toDto(tipoVehiculo);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTipoVehiculoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tipoVehiculoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TipoVehiculo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTipoVehiculo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tipoVehiculo.setId(longCount.incrementAndGet());

        // Create the TipoVehiculo
        TipoVehiculoDTO tipoVehiculoDTO = tipoVehiculoMapper.toDto(tipoVehiculo);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTipoVehiculoMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tipoVehiculoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TipoVehiculo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTipoVehiculoWithPatch() throws Exception {
        // Initialize the database
        insertedTipoVehiculo = tipoVehiculoRepository.saveAndFlush(tipoVehiculo);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tipoVehiculo using partial update
        TipoVehiculo partialUpdatedTipoVehiculo = new TipoVehiculo();
        partialUpdatedTipoVehiculo.setId(tipoVehiculo.getId());

        restTipoVehiculoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTipoVehiculo.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTipoVehiculo))
            )
            .andExpect(status().isOk());

        // Validate the TipoVehiculo in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTipoVehiculoUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedTipoVehiculo, tipoVehiculo),
            getPersistedTipoVehiculo(tipoVehiculo)
        );
    }

    @Test
    @Transactional
    void fullUpdateTipoVehiculoWithPatch() throws Exception {
        // Initialize the database
        insertedTipoVehiculo = tipoVehiculoRepository.saveAndFlush(tipoVehiculo);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tipoVehiculo using partial update
        TipoVehiculo partialUpdatedTipoVehiculo = new TipoVehiculo();
        partialUpdatedTipoVehiculo.setId(tipoVehiculo.getId());

        partialUpdatedTipoVehiculo.nomVehiculo(UPDATED_NOM_VEHICULO).activo(UPDATED_ACTIVO);

        restTipoVehiculoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTipoVehiculo.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTipoVehiculo))
            )
            .andExpect(status().isOk());

        // Validate the TipoVehiculo in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTipoVehiculoUpdatableFieldsEquals(partialUpdatedTipoVehiculo, getPersistedTipoVehiculo(partialUpdatedTipoVehiculo));
    }

    @Test
    @Transactional
    void patchNonExistingTipoVehiculo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tipoVehiculo.setId(longCount.incrementAndGet());

        // Create the TipoVehiculo
        TipoVehiculoDTO tipoVehiculoDTO = tipoVehiculoMapper.toDto(tipoVehiculo);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTipoVehiculoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, tipoVehiculoDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(tipoVehiculoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TipoVehiculo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTipoVehiculo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tipoVehiculo.setId(longCount.incrementAndGet());

        // Create the TipoVehiculo
        TipoVehiculoDTO tipoVehiculoDTO = tipoVehiculoMapper.toDto(tipoVehiculo);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTipoVehiculoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(tipoVehiculoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TipoVehiculo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTipoVehiculo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tipoVehiculo.setId(longCount.incrementAndGet());

        // Create the TipoVehiculo
        TipoVehiculoDTO tipoVehiculoDTO = tipoVehiculoMapper.toDto(tipoVehiculo);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTipoVehiculoMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(tipoVehiculoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TipoVehiculo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTipoVehiculo() throws Exception {
        // Initialize the database
        insertedTipoVehiculo = tipoVehiculoRepository.saveAndFlush(tipoVehiculo);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the tipoVehiculo
        restTipoVehiculoMockMvc
            .perform(delete(ENTITY_API_URL_ID, tipoVehiculo.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return tipoVehiculoRepository.count();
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

    protected TipoVehiculo getPersistedTipoVehiculo(TipoVehiculo tipoVehiculo) {
        return tipoVehiculoRepository.findById(tipoVehiculo.getId()).orElseThrow();
    }

    protected void assertPersistedTipoVehiculoToMatchAllProperties(TipoVehiculo expectedTipoVehiculo) {
        assertTipoVehiculoAllPropertiesEquals(expectedTipoVehiculo, getPersistedTipoVehiculo(expectedTipoVehiculo));
    }

    protected void assertPersistedTipoVehiculoToMatchUpdatableProperties(TipoVehiculo expectedTipoVehiculo) {
        assertTipoVehiculoAllUpdatablePropertiesEquals(expectedTipoVehiculo, getPersistedTipoVehiculo(expectedTipoVehiculo));
    }
}
