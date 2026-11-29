package com.mycompany.motogo.web.rest;

import static com.mycompany.motogo.domain.ModeloMotoAsserts.*;
import static com.mycompany.motogo.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.motogo.IntegrationTest;
import com.mycompany.motogo.domain.MarcaMoto;
import com.mycompany.motogo.domain.ModeloMoto;
import com.mycompany.motogo.repository.ModeloMotoRepository;
import com.mycompany.motogo.service.ModeloMotoService;
import com.mycompany.motogo.service.dto.ModeloMotoDTO;
import com.mycompany.motogo.service.mapper.ModeloMotoMapper;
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
 * Integration tests for the {@link ModeloMotoResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class ModeloMotoResourceIT {

    private static final String DEFAULT_NOMBRE_MODELO = "AAAAAAAAAA";
    private static final String UPDATED_NOMBRE_MODELO = "BBBBBBBBBB";

    private static final Integer DEFAULT_CILINDRAJE = 1;
    private static final Integer UPDATED_CILINDRAJE = 2;

    private static final String ENTITY_API_URL = "/api/modelo-motos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ModeloMotoRepository modeloMotoRepository;

    @Mock
    private ModeloMotoRepository modeloMotoRepositoryMock;

    @Autowired
    private ModeloMotoMapper modeloMotoMapper;

    @Mock
    private ModeloMotoService modeloMotoServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restModeloMotoMockMvc;

    private ModeloMoto modeloMoto;

    private ModeloMoto insertedModeloMoto;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ModeloMoto createEntity(EntityManager em) {
        ModeloMoto modeloMoto = new ModeloMoto().nombreModelo(DEFAULT_NOMBRE_MODELO).cilindraje(DEFAULT_CILINDRAJE);
        // Add required entity
        MarcaMoto marcaMoto;
        if (TestUtil.findAll(em, MarcaMoto.class).isEmpty()) {
            marcaMoto = MarcaMotoResourceIT.createEntity();
            em.persist(marcaMoto);
            em.flush();
        } else {
            marcaMoto = TestUtil.findAll(em, MarcaMoto.class).getFirst();
        }
        modeloMoto.setMarcaMoto(marcaMoto);
        return modeloMoto;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ModeloMoto createUpdatedEntity(EntityManager em) {
        ModeloMoto updatedModeloMoto = new ModeloMoto().nombreModelo(UPDATED_NOMBRE_MODELO).cilindraje(UPDATED_CILINDRAJE);
        // Add required entity
        MarcaMoto marcaMoto;
        if (TestUtil.findAll(em, MarcaMoto.class).isEmpty()) {
            marcaMoto = MarcaMotoResourceIT.createUpdatedEntity();
            em.persist(marcaMoto);
            em.flush();
        } else {
            marcaMoto = TestUtil.findAll(em, MarcaMoto.class).getFirst();
        }
        updatedModeloMoto.setMarcaMoto(marcaMoto);
        return updatedModeloMoto;
    }

    @BeforeEach
    void initTest() {
        modeloMoto = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedModeloMoto != null) {
            modeloMotoRepository.delete(insertedModeloMoto);
            insertedModeloMoto = null;
        }
    }

    @Test
    @Transactional
    void createModeloMoto() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ModeloMoto
        ModeloMotoDTO modeloMotoDTO = modeloMotoMapper.toDto(modeloMoto);
        var returnedModeloMotoDTO = om.readValue(
            restModeloMotoMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(modeloMotoDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ModeloMotoDTO.class
        );

        // Validate the ModeloMoto in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedModeloMoto = modeloMotoMapper.toEntity(returnedModeloMotoDTO);
        assertModeloMotoUpdatableFieldsEquals(returnedModeloMoto, getPersistedModeloMoto(returnedModeloMoto));

        insertedModeloMoto = returnedModeloMoto;
    }

    @Test
    @Transactional
    void createModeloMotoWithExistingId() throws Exception {
        // Create the ModeloMoto with an existing ID
        modeloMoto.setId(1L);
        ModeloMotoDTO modeloMotoDTO = modeloMotoMapper.toDto(modeloMoto);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restModeloMotoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(modeloMotoDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ModeloMoto in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkNombreModeloIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        modeloMoto.setNombreModelo(null);

        // Create the ModeloMoto, which fails.
        ModeloMotoDTO modeloMotoDTO = modeloMotoMapper.toDto(modeloMoto);

        restModeloMotoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(modeloMotoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkCilindrajeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        modeloMoto.setCilindraje(null);

        // Create the ModeloMoto, which fails.
        ModeloMotoDTO modeloMotoDTO = modeloMotoMapper.toDto(modeloMoto);

        restModeloMotoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(modeloMotoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllModeloMotos() throws Exception {
        // Initialize the database
        insertedModeloMoto = modeloMotoRepository.saveAndFlush(modeloMoto);

        // Get all the modeloMotoList
        restModeloMotoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(modeloMoto.getId().intValue())))
            .andExpect(jsonPath("$.[*].nombreModelo").value(hasItem(DEFAULT_NOMBRE_MODELO)))
            .andExpect(jsonPath("$.[*].cilindraje").value(hasItem(DEFAULT_CILINDRAJE)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllModeloMotosWithEagerRelationshipsIsEnabled() throws Exception {
        when(modeloMotoServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restModeloMotoMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(modeloMotoServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllModeloMotosWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(modeloMotoServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restModeloMotoMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(modeloMotoRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getModeloMoto() throws Exception {
        // Initialize the database
        insertedModeloMoto = modeloMotoRepository.saveAndFlush(modeloMoto);

        // Get the modeloMoto
        restModeloMotoMockMvc
            .perform(get(ENTITY_API_URL_ID, modeloMoto.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(modeloMoto.getId().intValue()))
            .andExpect(jsonPath("$.nombreModelo").value(DEFAULT_NOMBRE_MODELO))
            .andExpect(jsonPath("$.cilindraje").value(DEFAULT_CILINDRAJE));
    }

    @Test
    @Transactional
    void getNonExistingModeloMoto() throws Exception {
        // Get the modeloMoto
        restModeloMotoMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingModeloMoto() throws Exception {
        // Initialize the database
        insertedModeloMoto = modeloMotoRepository.saveAndFlush(modeloMoto);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the modeloMoto
        ModeloMoto updatedModeloMoto = modeloMotoRepository.findById(modeloMoto.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedModeloMoto are not directly saved in db
        em.detach(updatedModeloMoto);
        updatedModeloMoto.nombreModelo(UPDATED_NOMBRE_MODELO).cilindraje(UPDATED_CILINDRAJE);
        ModeloMotoDTO modeloMotoDTO = modeloMotoMapper.toDto(updatedModeloMoto);

        restModeloMotoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, modeloMotoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(modeloMotoDTO))
            )
            .andExpect(status().isOk());

        // Validate the ModeloMoto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedModeloMotoToMatchAllProperties(updatedModeloMoto);
    }

    @Test
    @Transactional
    void putNonExistingModeloMoto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        modeloMoto.setId(longCount.incrementAndGet());

        // Create the ModeloMoto
        ModeloMotoDTO modeloMotoDTO = modeloMotoMapper.toDto(modeloMoto);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restModeloMotoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, modeloMotoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(modeloMotoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ModeloMoto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchModeloMoto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        modeloMoto.setId(longCount.incrementAndGet());

        // Create the ModeloMoto
        ModeloMotoDTO modeloMotoDTO = modeloMotoMapper.toDto(modeloMoto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restModeloMotoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(modeloMotoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ModeloMoto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamModeloMoto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        modeloMoto.setId(longCount.incrementAndGet());

        // Create the ModeloMoto
        ModeloMotoDTO modeloMotoDTO = modeloMotoMapper.toDto(modeloMoto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restModeloMotoMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(modeloMotoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ModeloMoto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateModeloMotoWithPatch() throws Exception {
        // Initialize the database
        insertedModeloMoto = modeloMotoRepository.saveAndFlush(modeloMoto);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the modeloMoto using partial update
        ModeloMoto partialUpdatedModeloMoto = new ModeloMoto();
        partialUpdatedModeloMoto.setId(modeloMoto.getId());

        partialUpdatedModeloMoto.cilindraje(UPDATED_CILINDRAJE);

        restModeloMotoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedModeloMoto.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedModeloMoto))
            )
            .andExpect(status().isOk());

        // Validate the ModeloMoto in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertModeloMotoUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedModeloMoto, modeloMoto),
            getPersistedModeloMoto(modeloMoto)
        );
    }

    @Test
    @Transactional
    void fullUpdateModeloMotoWithPatch() throws Exception {
        // Initialize the database
        insertedModeloMoto = modeloMotoRepository.saveAndFlush(modeloMoto);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the modeloMoto using partial update
        ModeloMoto partialUpdatedModeloMoto = new ModeloMoto();
        partialUpdatedModeloMoto.setId(modeloMoto.getId());

        partialUpdatedModeloMoto.nombreModelo(UPDATED_NOMBRE_MODELO).cilindraje(UPDATED_CILINDRAJE);

        restModeloMotoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedModeloMoto.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedModeloMoto))
            )
            .andExpect(status().isOk());

        // Validate the ModeloMoto in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertModeloMotoUpdatableFieldsEquals(partialUpdatedModeloMoto, getPersistedModeloMoto(partialUpdatedModeloMoto));
    }

    @Test
    @Transactional
    void patchNonExistingModeloMoto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        modeloMoto.setId(longCount.incrementAndGet());

        // Create the ModeloMoto
        ModeloMotoDTO modeloMotoDTO = modeloMotoMapper.toDto(modeloMoto);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restModeloMotoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, modeloMotoDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(modeloMotoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ModeloMoto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchModeloMoto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        modeloMoto.setId(longCount.incrementAndGet());

        // Create the ModeloMoto
        ModeloMotoDTO modeloMotoDTO = modeloMotoMapper.toDto(modeloMoto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restModeloMotoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(modeloMotoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ModeloMoto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamModeloMoto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        modeloMoto.setId(longCount.incrementAndGet());

        // Create the ModeloMoto
        ModeloMotoDTO modeloMotoDTO = modeloMotoMapper.toDto(modeloMoto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restModeloMotoMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(modeloMotoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ModeloMoto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteModeloMoto() throws Exception {
        // Initialize the database
        insertedModeloMoto = modeloMotoRepository.saveAndFlush(modeloMoto);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the modeloMoto
        restModeloMotoMockMvc
            .perform(delete(ENTITY_API_URL_ID, modeloMoto.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return modeloMotoRepository.count();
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

    protected ModeloMoto getPersistedModeloMoto(ModeloMoto modeloMoto) {
        return modeloMotoRepository.findById(modeloMoto.getId()).orElseThrow();
    }

    protected void assertPersistedModeloMotoToMatchAllProperties(ModeloMoto expectedModeloMoto) {
        assertModeloMotoAllPropertiesEquals(expectedModeloMoto, getPersistedModeloMoto(expectedModeloMoto));
    }

    protected void assertPersistedModeloMotoToMatchUpdatableProperties(ModeloMoto expectedModeloMoto) {
        assertModeloMotoAllUpdatablePropertiesEquals(expectedModeloMoto, getPersistedModeloMoto(expectedModeloMoto));
    }
}
