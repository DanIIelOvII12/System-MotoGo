package com.mycompany.motogo.web.rest;

import static com.mycompany.motogo.domain.MetodoPagoAsserts.*;
import static com.mycompany.motogo.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.motogo.IntegrationTest;
import com.mycompany.motogo.domain.MetodoPago;
import com.mycompany.motogo.repository.MetodoPagoRepository;
import com.mycompany.motogo.service.dto.MetodoPagoDTO;
import com.mycompany.motogo.service.mapper.MetodoPagoMapper;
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
 * Integration tests for the {@link MetodoPagoResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class MetodoPagoResourceIT {

    private static final String DEFAULT_NOMBRE = "AAAAAAAAAA";
    private static final String UPDATED_NOMBRE = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/metodo-pagos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MetodoPagoRepository metodoPagoRepository;

    @Autowired
    private MetodoPagoMapper metodoPagoMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMetodoPagoMockMvc;

    private MetodoPago metodoPago;

    private MetodoPago insertedMetodoPago;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MetodoPago createEntity() {
        return new MetodoPago().nombre(DEFAULT_NOMBRE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MetodoPago createUpdatedEntity() {
        return new MetodoPago().nombre(UPDATED_NOMBRE);
    }

    @BeforeEach
    void initTest() {
        metodoPago = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedMetodoPago != null) {
            metodoPagoRepository.delete(insertedMetodoPago);
            insertedMetodoPago = null;
        }
    }

    @Test
    @Transactional
    void createMetodoPago() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MetodoPago
        MetodoPagoDTO metodoPagoDTO = metodoPagoMapper.toDto(metodoPago);
        var returnedMetodoPagoDTO = om.readValue(
            restMetodoPagoMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(metodoPagoDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MetodoPagoDTO.class
        );

        // Validate the MetodoPago in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedMetodoPago = metodoPagoMapper.toEntity(returnedMetodoPagoDTO);
        assertMetodoPagoUpdatableFieldsEquals(returnedMetodoPago, getPersistedMetodoPago(returnedMetodoPago));

        insertedMetodoPago = returnedMetodoPago;
    }

    @Test
    @Transactional
    void createMetodoPagoWithExistingId() throws Exception {
        // Create the MetodoPago with an existing ID
        metodoPago.setId(1L);
        MetodoPagoDTO metodoPagoDTO = metodoPagoMapper.toDto(metodoPago);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMetodoPagoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(metodoPagoDTO)))
            .andExpect(status().isBadRequest());

        // Validate the MetodoPago in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkNombreIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        metodoPago.setNombre(null);

        // Create the MetodoPago, which fails.
        MetodoPagoDTO metodoPagoDTO = metodoPagoMapper.toDto(metodoPago);

        restMetodoPagoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(metodoPagoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllMetodoPagos() throws Exception {
        // Initialize the database
        insertedMetodoPago = metodoPagoRepository.saveAndFlush(metodoPago);

        // Get all the metodoPagoList
        restMetodoPagoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(metodoPago.getId().intValue())))
            .andExpect(jsonPath("$.[*].nombre").value(hasItem(DEFAULT_NOMBRE)));
    }

    @Test
    @Transactional
    void getMetodoPago() throws Exception {
        // Initialize the database
        insertedMetodoPago = metodoPagoRepository.saveAndFlush(metodoPago);

        // Get the metodoPago
        restMetodoPagoMockMvc
            .perform(get(ENTITY_API_URL_ID, metodoPago.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(metodoPago.getId().intValue()))
            .andExpect(jsonPath("$.nombre").value(DEFAULT_NOMBRE));
    }

    @Test
    @Transactional
    void getNonExistingMetodoPago() throws Exception {
        // Get the metodoPago
        restMetodoPagoMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMetodoPago() throws Exception {
        // Initialize the database
        insertedMetodoPago = metodoPagoRepository.saveAndFlush(metodoPago);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the metodoPago
        MetodoPago updatedMetodoPago = metodoPagoRepository.findById(metodoPago.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedMetodoPago are not directly saved in db
        em.detach(updatedMetodoPago);
        updatedMetodoPago.nombre(UPDATED_NOMBRE);
        MetodoPagoDTO metodoPagoDTO = metodoPagoMapper.toDto(updatedMetodoPago);

        restMetodoPagoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, metodoPagoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(metodoPagoDTO))
            )
            .andExpect(status().isOk());

        // Validate the MetodoPago in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMetodoPagoToMatchAllProperties(updatedMetodoPago);
    }

    @Test
    @Transactional
    void putNonExistingMetodoPago() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        metodoPago.setId(longCount.incrementAndGet());

        // Create the MetodoPago
        MetodoPagoDTO metodoPagoDTO = metodoPagoMapper.toDto(metodoPago);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMetodoPagoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, metodoPagoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(metodoPagoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MetodoPago in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMetodoPago() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        metodoPago.setId(longCount.incrementAndGet());

        // Create the MetodoPago
        MetodoPagoDTO metodoPagoDTO = metodoPagoMapper.toDto(metodoPago);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMetodoPagoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(metodoPagoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MetodoPago in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMetodoPago() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        metodoPago.setId(longCount.incrementAndGet());

        // Create the MetodoPago
        MetodoPagoDTO metodoPagoDTO = metodoPagoMapper.toDto(metodoPago);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMetodoPagoMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(metodoPagoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MetodoPago in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMetodoPagoWithPatch() throws Exception {
        // Initialize the database
        insertedMetodoPago = metodoPagoRepository.saveAndFlush(metodoPago);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the metodoPago using partial update
        MetodoPago partialUpdatedMetodoPago = new MetodoPago();
        partialUpdatedMetodoPago.setId(metodoPago.getId());

        restMetodoPagoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMetodoPago.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMetodoPago))
            )
            .andExpect(status().isOk());

        // Validate the MetodoPago in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMetodoPagoUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMetodoPago, metodoPago),
            getPersistedMetodoPago(metodoPago)
        );
    }

    @Test
    @Transactional
    void fullUpdateMetodoPagoWithPatch() throws Exception {
        // Initialize the database
        insertedMetodoPago = metodoPagoRepository.saveAndFlush(metodoPago);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the metodoPago using partial update
        MetodoPago partialUpdatedMetodoPago = new MetodoPago();
        partialUpdatedMetodoPago.setId(metodoPago.getId());

        partialUpdatedMetodoPago.nombre(UPDATED_NOMBRE);

        restMetodoPagoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMetodoPago.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMetodoPago))
            )
            .andExpect(status().isOk());

        // Validate the MetodoPago in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMetodoPagoUpdatableFieldsEquals(partialUpdatedMetodoPago, getPersistedMetodoPago(partialUpdatedMetodoPago));
    }

    @Test
    @Transactional
    void patchNonExistingMetodoPago() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        metodoPago.setId(longCount.incrementAndGet());

        // Create the MetodoPago
        MetodoPagoDTO metodoPagoDTO = metodoPagoMapper.toDto(metodoPago);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMetodoPagoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, metodoPagoDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(metodoPagoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MetodoPago in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMetodoPago() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        metodoPago.setId(longCount.incrementAndGet());

        // Create the MetodoPago
        MetodoPagoDTO metodoPagoDTO = metodoPagoMapper.toDto(metodoPago);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMetodoPagoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(metodoPagoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MetodoPago in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMetodoPago() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        metodoPago.setId(longCount.incrementAndGet());

        // Create the MetodoPago
        MetodoPagoDTO metodoPagoDTO = metodoPagoMapper.toDto(metodoPago);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMetodoPagoMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(metodoPagoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MetodoPago in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMetodoPago() throws Exception {
        // Initialize the database
        insertedMetodoPago = metodoPagoRepository.saveAndFlush(metodoPago);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the metodoPago
        restMetodoPagoMockMvc
            .perform(delete(ENTITY_API_URL_ID, metodoPago.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return metodoPagoRepository.count();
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

    protected MetodoPago getPersistedMetodoPago(MetodoPago metodoPago) {
        return metodoPagoRepository.findById(metodoPago.getId()).orElseThrow();
    }

    protected void assertPersistedMetodoPagoToMatchAllProperties(MetodoPago expectedMetodoPago) {
        assertMetodoPagoAllPropertiesEquals(expectedMetodoPago, getPersistedMetodoPago(expectedMetodoPago));
    }

    protected void assertPersistedMetodoPagoToMatchUpdatableProperties(MetodoPago expectedMetodoPago) {
        assertMetodoPagoAllUpdatablePropertiesEquals(expectedMetodoPago, getPersistedMetodoPago(expectedMetodoPago));
    }
}
