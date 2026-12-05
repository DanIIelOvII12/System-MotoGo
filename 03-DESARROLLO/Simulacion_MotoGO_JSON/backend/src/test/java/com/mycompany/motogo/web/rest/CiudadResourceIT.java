package com.mycompany.motogo.web.rest;

import static com.mycompany.motogo.domain.CiudadAsserts.*;
import static com.mycompany.motogo.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.motogo.IntegrationTest;
import com.mycompany.motogo.domain.Ciudad;
import com.mycompany.motogo.domain.Departamento;
import com.mycompany.motogo.repository.CiudadRepository;
import com.mycompany.motogo.service.CiudadService;
import com.mycompany.motogo.service.dto.CiudadDTO;
import com.mycompany.motogo.service.mapper.CiudadMapper;
import jakarta.persistence.EntityManager;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link CiudadResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class CiudadResourceIT {

    private static final String DEFAULT_NOMBRE_CIUDAD = "AAAAAAAAAA";
    private static final String UPDATED_NOMBRE_CIUDAD = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/ciudads";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private CiudadRepository ciudadRepository;

    @Mock
    private CiudadRepository ciudadRepositoryMock;

    @Autowired
    private CiudadMapper ciudadMapper;

    @Mock
    private CiudadService ciudadServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restCiudadMockMvc;

    private Ciudad ciudad;

    private Ciudad insertedCiudad;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Ciudad createEntity(EntityManager em) {
        Ciudad ciudad = new Ciudad().nombreCiudad(DEFAULT_NOMBRE_CIUDAD);
        // Add required entity
        Departamento departamento;
        if (TestUtil.findAll(em, Departamento.class).isEmpty()) {
            departamento = DepartamentoResourceIT.createEntity();
            em.persist(departamento);
            em.flush();
        } else {
            departamento = TestUtil.findAll(em, Departamento.class).getFirst();
        }
        ciudad.setDepartamento(departamento);
        return ciudad;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Ciudad createUpdatedEntity(EntityManager em) {
        Ciudad updatedCiudad = new Ciudad().nombreCiudad(UPDATED_NOMBRE_CIUDAD);
        // Add required entity
        Departamento departamento;
        if (TestUtil.findAll(em, Departamento.class).isEmpty()) {
            departamento = DepartamentoResourceIT.createUpdatedEntity();
            em.persist(departamento);
            em.flush();
        } else {
            departamento = TestUtil.findAll(em, Departamento.class).getFirst();
        }
        updatedCiudad.setDepartamento(departamento);
        return updatedCiudad;
    }

    @BeforeEach
    void initTest() {
        ciudad = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedCiudad != null) {
            ciudadRepository.delete(insertedCiudad);
            insertedCiudad = null;
        }
    }

    @Test
    @Transactional
    void createCiudad() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Ciudad
        CiudadDTO ciudadDTO = ciudadMapper.toDto(ciudad);
        var returnedCiudadDTO = om.readValue(
            restCiudadMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ciudadDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            CiudadDTO.class
        );

        // Validate the Ciudad in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedCiudad = ciudadMapper.toEntity(returnedCiudadDTO);
        assertCiudadUpdatableFieldsEquals(returnedCiudad, getPersistedCiudad(returnedCiudad));

        insertedCiudad = returnedCiudad;
    }

    @Test
    @Transactional
    void createCiudadWithExistingId() throws Exception {
        // Create the Ciudad with an existing ID
        ciudad.setId(1L);
        CiudadDTO ciudadDTO = ciudadMapper.toDto(ciudad);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restCiudadMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ciudadDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Ciudad in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkNombreCiudadIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        ciudad.setNombreCiudad(null);

        // Create the Ciudad, which fails.
        CiudadDTO ciudadDTO = ciudadMapper.toDto(ciudad);

        restCiudadMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ciudadDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllCiudads() throws Exception {
        // Initialize the database
        insertedCiudad = ciudadRepository.saveAndFlush(ciudad);

        // Get all the ciudadList
        restCiudadMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(ciudad.getId().intValue())))
            .andExpect(jsonPath("$.[*].nombreCiudad").value(hasItem(DEFAULT_NOMBRE_CIUDAD)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllCiudadsWithEagerRelationshipsIsEnabled() throws Exception {
        when(ciudadServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restCiudadMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(ciudadServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllCiudadsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(ciudadServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restCiudadMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(ciudadRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getCiudad() throws Exception {
        // Initialize the database
        insertedCiudad = ciudadRepository.saveAndFlush(ciudad);

        // Get the ciudad
        restCiudadMockMvc
            .perform(get(ENTITY_API_URL_ID, ciudad.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(ciudad.getId().intValue()))
            .andExpect(jsonPath("$.nombreCiudad").value(DEFAULT_NOMBRE_CIUDAD));
    }

    @Test
    @Transactional
    void getNonExistingCiudad() throws Exception {
        // Get the ciudad
        restCiudadMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingCiudad() throws Exception {
        // Initialize the database
        insertedCiudad = ciudadRepository.saveAndFlush(ciudad);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the ciudad
        Ciudad updatedCiudad = ciudadRepository.findById(ciudad.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedCiudad are not directly saved in db
        em.detach(updatedCiudad);
        updatedCiudad.nombreCiudad(UPDATED_NOMBRE_CIUDAD);
        CiudadDTO ciudadDTO = ciudadMapper.toDto(updatedCiudad);

        restCiudadMockMvc
            .perform(
                put(ENTITY_API_URL_ID, ciudadDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ciudadDTO))
            )
            .andExpect(status().isOk());

        // Validate the Ciudad in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedCiudadToMatchAllProperties(updatedCiudad);
    }

    @Test
    @Transactional
    void putNonExistingCiudad() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ciudad.setId(longCount.incrementAndGet());

        // Create the Ciudad
        CiudadDTO ciudadDTO = ciudadMapper.toDto(ciudad);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCiudadMockMvc
            .perform(
                put(ENTITY_API_URL_ID, ciudadDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ciudadDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Ciudad in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchCiudad() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ciudad.setId(longCount.incrementAndGet());

        // Create the Ciudad
        CiudadDTO ciudadDTO = ciudadMapper.toDto(ciudad);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCiudadMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(ciudadDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Ciudad in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamCiudad() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ciudad.setId(longCount.incrementAndGet());

        // Create the Ciudad
        CiudadDTO ciudadDTO = ciudadMapper.toDto(ciudad);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCiudadMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ciudadDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Ciudad in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateCiudadWithPatch() throws Exception {
        // Initialize the database
        insertedCiudad = ciudadRepository.saveAndFlush(ciudad);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the ciudad using partial update
        Ciudad partialUpdatedCiudad = new Ciudad();
        partialUpdatedCiudad.setId(ciudad.getId());

        partialUpdatedCiudad.nombreCiudad(UPDATED_NOMBRE_CIUDAD);

        restCiudadMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCiudad.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCiudad))
            )
            .andExpect(status().isOk());

        // Validate the Ciudad in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCiudadUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedCiudad, ciudad), getPersistedCiudad(ciudad));
    }

    @Test
    @Transactional
    void fullUpdateCiudadWithPatch() throws Exception {
        // Initialize the database
        insertedCiudad = ciudadRepository.saveAndFlush(ciudad);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the ciudad using partial update
        Ciudad partialUpdatedCiudad = new Ciudad();
        partialUpdatedCiudad.setId(ciudad.getId());

        partialUpdatedCiudad.nombreCiudad(UPDATED_NOMBRE_CIUDAD);

        restCiudadMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCiudad.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCiudad))
            )
            .andExpect(status().isOk());

        // Validate the Ciudad in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCiudadUpdatableFieldsEquals(partialUpdatedCiudad, getPersistedCiudad(partialUpdatedCiudad));
    }

    @Test
    @Transactional
    void patchNonExistingCiudad() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ciudad.setId(longCount.incrementAndGet());

        // Create the Ciudad
        CiudadDTO ciudadDTO = ciudadMapper.toDto(ciudad);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCiudadMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, ciudadDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(ciudadDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Ciudad in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchCiudad() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ciudad.setId(longCount.incrementAndGet());

        // Create the Ciudad
        CiudadDTO ciudadDTO = ciudadMapper.toDto(ciudad);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCiudadMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(ciudadDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Ciudad in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamCiudad() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ciudad.setId(longCount.incrementAndGet());

        // Create the Ciudad
        CiudadDTO ciudadDTO = ciudadMapper.toDto(ciudad);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCiudadMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(ciudadDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Ciudad in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteCiudad() throws Exception {
        // Initialize the database
        insertedCiudad = ciudadRepository.saveAndFlush(ciudad);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the ciudad
        restCiudadMockMvc
            .perform(delete(ENTITY_API_URL_ID, ciudad.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return ciudadRepository.count();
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

    protected Ciudad getPersistedCiudad(Ciudad ciudad) {
        return ciudadRepository.findById(ciudad.getId()).orElseThrow();
    }

    protected void assertPersistedCiudadToMatchAllProperties(Ciudad expectedCiudad) {
        assertCiudadAllPropertiesEquals(expectedCiudad, getPersistedCiudad(expectedCiudad));
    }

    protected void assertPersistedCiudadToMatchUpdatableProperties(Ciudad expectedCiudad) {
        assertCiudadAllUpdatablePropertiesEquals(expectedCiudad, getPersistedCiudad(expectedCiudad));
    }
}
