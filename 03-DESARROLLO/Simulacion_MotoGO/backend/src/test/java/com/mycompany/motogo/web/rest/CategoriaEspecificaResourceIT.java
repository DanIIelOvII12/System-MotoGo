package com.mycompany.motogo.web.rest;

import static com.mycompany.motogo.domain.CategoriaEspecificaAsserts.*;
import static com.mycompany.motogo.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.motogo.IntegrationTest;
import com.mycompany.motogo.domain.CategoriaEspecifica;
import com.mycompany.motogo.domain.CategoriaProducto;
import com.mycompany.motogo.repository.CategoriaEspecificaRepository;
import com.mycompany.motogo.service.CategoriaEspecificaService;
import com.mycompany.motogo.service.dto.CategoriaEspecificaDTO;
import com.mycompany.motogo.service.mapper.CategoriaEspecificaMapper;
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
 * Integration tests for the {@link CategoriaEspecificaResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class CategoriaEspecificaResourceIT {

    private static final String DEFAULT_NOMBRE = "AAAAAAAAAA";
    private static final String UPDATED_NOMBRE = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPCION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPCION = "BBBBBBBBBB";

    private static final Boolean DEFAULT_ACTIVO = false;
    private static final Boolean UPDATED_ACTIVO = true;

    private static final String ENTITY_API_URL = "/api/categoria-especificas";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private CategoriaEspecificaRepository categoriaEspecificaRepository;

    @Mock
    private CategoriaEspecificaRepository categoriaEspecificaRepositoryMock;

    @Autowired
    private CategoriaEspecificaMapper categoriaEspecificaMapper;

    @Mock
    private CategoriaEspecificaService categoriaEspecificaServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restCategoriaEspecificaMockMvc;

    private CategoriaEspecifica categoriaEspecifica;

    private CategoriaEspecifica insertedCategoriaEspecifica;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static CategoriaEspecifica createEntity(EntityManager em) {
        CategoriaEspecifica categoriaEspecifica = new CategoriaEspecifica()
            .nombre(DEFAULT_NOMBRE)
            .descripcion(DEFAULT_DESCRIPCION)
            .activo(DEFAULT_ACTIVO);
        // Add required entity
        CategoriaProducto categoriaProducto;
        if (TestUtil.findAll(em, CategoriaProducto.class).isEmpty()) {
            categoriaProducto = CategoriaProductoResourceIT.createEntity();
            em.persist(categoriaProducto);
            em.flush();
        } else {
            categoriaProducto = TestUtil.findAll(em, CategoriaProducto.class).getFirst();
        }
        categoriaEspecifica.setCategoriaProducto(categoriaProducto);
        return categoriaEspecifica;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static CategoriaEspecifica createUpdatedEntity(EntityManager em) {
        CategoriaEspecifica updatedCategoriaEspecifica = new CategoriaEspecifica()
            .nombre(UPDATED_NOMBRE)
            .descripcion(UPDATED_DESCRIPCION)
            .activo(UPDATED_ACTIVO);
        // Add required entity
        CategoriaProducto categoriaProducto;
        if (TestUtil.findAll(em, CategoriaProducto.class).isEmpty()) {
            categoriaProducto = CategoriaProductoResourceIT.createUpdatedEntity();
            em.persist(categoriaProducto);
            em.flush();
        } else {
            categoriaProducto = TestUtil.findAll(em, CategoriaProducto.class).getFirst();
        }
        updatedCategoriaEspecifica.setCategoriaProducto(categoriaProducto);
        return updatedCategoriaEspecifica;
    }

    @BeforeEach
    void initTest() {
        categoriaEspecifica = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedCategoriaEspecifica != null) {
            categoriaEspecificaRepository.delete(insertedCategoriaEspecifica);
            insertedCategoriaEspecifica = null;
        }
    }

    @Test
    @Transactional
    void createCategoriaEspecifica() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the CategoriaEspecifica
        CategoriaEspecificaDTO categoriaEspecificaDTO = categoriaEspecificaMapper.toDto(categoriaEspecifica);
        var returnedCategoriaEspecificaDTO = om.readValue(
            restCategoriaEspecificaMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(categoriaEspecificaDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            CategoriaEspecificaDTO.class
        );

        // Validate the CategoriaEspecifica in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedCategoriaEspecifica = categoriaEspecificaMapper.toEntity(returnedCategoriaEspecificaDTO);
        assertCategoriaEspecificaUpdatableFieldsEquals(
            returnedCategoriaEspecifica,
            getPersistedCategoriaEspecifica(returnedCategoriaEspecifica)
        );

        insertedCategoriaEspecifica = returnedCategoriaEspecifica;
    }

    @Test
    @Transactional
    void createCategoriaEspecificaWithExistingId() throws Exception {
        // Create the CategoriaEspecifica with an existing ID
        categoriaEspecifica.setId(1L);
        CategoriaEspecificaDTO categoriaEspecificaDTO = categoriaEspecificaMapper.toDto(categoriaEspecifica);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restCategoriaEspecificaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(categoriaEspecificaDTO)))
            .andExpect(status().isBadRequest());

        // Validate the CategoriaEspecifica in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkNombreIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        categoriaEspecifica.setNombre(null);

        // Create the CategoriaEspecifica, which fails.
        CategoriaEspecificaDTO categoriaEspecificaDTO = categoriaEspecificaMapper.toDto(categoriaEspecifica);

        restCategoriaEspecificaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(categoriaEspecificaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkActivoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        categoriaEspecifica.setActivo(null);

        // Create the CategoriaEspecifica, which fails.
        CategoriaEspecificaDTO categoriaEspecificaDTO = categoriaEspecificaMapper.toDto(categoriaEspecifica);

        restCategoriaEspecificaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(categoriaEspecificaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllCategoriaEspecificas() throws Exception {
        // Initialize the database
        insertedCategoriaEspecifica = categoriaEspecificaRepository.saveAndFlush(categoriaEspecifica);

        // Get all the categoriaEspecificaList
        restCategoriaEspecificaMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(categoriaEspecifica.getId().intValue())))
            .andExpect(jsonPath("$.[*].nombre").value(hasItem(DEFAULT_NOMBRE)))
            .andExpect(jsonPath("$.[*].descripcion").value(hasItem(DEFAULT_DESCRIPCION)))
            .andExpect(jsonPath("$.[*].activo").value(hasItem(DEFAULT_ACTIVO)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllCategoriaEspecificasWithEagerRelationshipsIsEnabled() throws Exception {
        when(categoriaEspecificaServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restCategoriaEspecificaMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(categoriaEspecificaServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllCategoriaEspecificasWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(categoriaEspecificaServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restCategoriaEspecificaMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(categoriaEspecificaRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getCategoriaEspecifica() throws Exception {
        // Initialize the database
        insertedCategoriaEspecifica = categoriaEspecificaRepository.saveAndFlush(categoriaEspecifica);

        // Get the categoriaEspecifica
        restCategoriaEspecificaMockMvc
            .perform(get(ENTITY_API_URL_ID, categoriaEspecifica.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(categoriaEspecifica.getId().intValue()))
            .andExpect(jsonPath("$.nombre").value(DEFAULT_NOMBRE))
            .andExpect(jsonPath("$.descripcion").value(DEFAULT_DESCRIPCION))
            .andExpect(jsonPath("$.activo").value(DEFAULT_ACTIVO));
    }

    @Test
    @Transactional
    void getNonExistingCategoriaEspecifica() throws Exception {
        // Get the categoriaEspecifica
        restCategoriaEspecificaMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingCategoriaEspecifica() throws Exception {
        // Initialize the database
        insertedCategoriaEspecifica = categoriaEspecificaRepository.saveAndFlush(categoriaEspecifica);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the categoriaEspecifica
        CategoriaEspecifica updatedCategoriaEspecifica = categoriaEspecificaRepository.findById(categoriaEspecifica.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedCategoriaEspecifica are not directly saved in db
        em.detach(updatedCategoriaEspecifica);
        updatedCategoriaEspecifica.nombre(UPDATED_NOMBRE).descripcion(UPDATED_DESCRIPCION).activo(UPDATED_ACTIVO);
        CategoriaEspecificaDTO categoriaEspecificaDTO = categoriaEspecificaMapper.toDto(updatedCategoriaEspecifica);

        restCategoriaEspecificaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, categoriaEspecificaDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(categoriaEspecificaDTO))
            )
            .andExpect(status().isOk());

        // Validate the CategoriaEspecifica in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedCategoriaEspecificaToMatchAllProperties(updatedCategoriaEspecifica);
    }

    @Test
    @Transactional
    void putNonExistingCategoriaEspecifica() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        categoriaEspecifica.setId(longCount.incrementAndGet());

        // Create the CategoriaEspecifica
        CategoriaEspecificaDTO categoriaEspecificaDTO = categoriaEspecificaMapper.toDto(categoriaEspecifica);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCategoriaEspecificaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, categoriaEspecificaDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(categoriaEspecificaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CategoriaEspecifica in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchCategoriaEspecifica() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        categoriaEspecifica.setId(longCount.incrementAndGet());

        // Create the CategoriaEspecifica
        CategoriaEspecificaDTO categoriaEspecificaDTO = categoriaEspecificaMapper.toDto(categoriaEspecifica);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCategoriaEspecificaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(categoriaEspecificaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CategoriaEspecifica in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamCategoriaEspecifica() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        categoriaEspecifica.setId(longCount.incrementAndGet());

        // Create the CategoriaEspecifica
        CategoriaEspecificaDTO categoriaEspecificaDTO = categoriaEspecificaMapper.toDto(categoriaEspecifica);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCategoriaEspecificaMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(categoriaEspecificaDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the CategoriaEspecifica in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateCategoriaEspecificaWithPatch() throws Exception {
        // Initialize the database
        insertedCategoriaEspecifica = categoriaEspecificaRepository.saveAndFlush(categoriaEspecifica);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the categoriaEspecifica using partial update
        CategoriaEspecifica partialUpdatedCategoriaEspecifica = new CategoriaEspecifica();
        partialUpdatedCategoriaEspecifica.setId(categoriaEspecifica.getId());

        partialUpdatedCategoriaEspecifica.descripcion(UPDATED_DESCRIPCION);

        restCategoriaEspecificaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCategoriaEspecifica.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCategoriaEspecifica))
            )
            .andExpect(status().isOk());

        // Validate the CategoriaEspecifica in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCategoriaEspecificaUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedCategoriaEspecifica, categoriaEspecifica),
            getPersistedCategoriaEspecifica(categoriaEspecifica)
        );
    }

    @Test
    @Transactional
    void fullUpdateCategoriaEspecificaWithPatch() throws Exception {
        // Initialize the database
        insertedCategoriaEspecifica = categoriaEspecificaRepository.saveAndFlush(categoriaEspecifica);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the categoriaEspecifica using partial update
        CategoriaEspecifica partialUpdatedCategoriaEspecifica = new CategoriaEspecifica();
        partialUpdatedCategoriaEspecifica.setId(categoriaEspecifica.getId());

        partialUpdatedCategoriaEspecifica.nombre(UPDATED_NOMBRE).descripcion(UPDATED_DESCRIPCION).activo(UPDATED_ACTIVO);

        restCategoriaEspecificaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCategoriaEspecifica.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCategoriaEspecifica))
            )
            .andExpect(status().isOk());

        // Validate the CategoriaEspecifica in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCategoriaEspecificaUpdatableFieldsEquals(
            partialUpdatedCategoriaEspecifica,
            getPersistedCategoriaEspecifica(partialUpdatedCategoriaEspecifica)
        );
    }

    @Test
    @Transactional
    void patchNonExistingCategoriaEspecifica() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        categoriaEspecifica.setId(longCount.incrementAndGet());

        // Create the CategoriaEspecifica
        CategoriaEspecificaDTO categoriaEspecificaDTO = categoriaEspecificaMapper.toDto(categoriaEspecifica);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCategoriaEspecificaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, categoriaEspecificaDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(categoriaEspecificaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CategoriaEspecifica in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchCategoriaEspecifica() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        categoriaEspecifica.setId(longCount.incrementAndGet());

        // Create the CategoriaEspecifica
        CategoriaEspecificaDTO categoriaEspecificaDTO = categoriaEspecificaMapper.toDto(categoriaEspecifica);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCategoriaEspecificaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(categoriaEspecificaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CategoriaEspecifica in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamCategoriaEspecifica() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        categoriaEspecifica.setId(longCount.incrementAndGet());

        // Create the CategoriaEspecifica
        CategoriaEspecificaDTO categoriaEspecificaDTO = categoriaEspecificaMapper.toDto(categoriaEspecifica);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCategoriaEspecificaMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(categoriaEspecificaDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the CategoriaEspecifica in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteCategoriaEspecifica() throws Exception {
        // Initialize the database
        insertedCategoriaEspecifica = categoriaEspecificaRepository.saveAndFlush(categoriaEspecifica);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the categoriaEspecifica
        restCategoriaEspecificaMockMvc
            .perform(delete(ENTITY_API_URL_ID, categoriaEspecifica.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return categoriaEspecificaRepository.count();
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

    protected CategoriaEspecifica getPersistedCategoriaEspecifica(CategoriaEspecifica categoriaEspecifica) {
        return categoriaEspecificaRepository.findById(categoriaEspecifica.getId()).orElseThrow();
    }

    protected void assertPersistedCategoriaEspecificaToMatchAllProperties(CategoriaEspecifica expectedCategoriaEspecifica) {
        assertCategoriaEspecificaAllPropertiesEquals(
            expectedCategoriaEspecifica,
            getPersistedCategoriaEspecifica(expectedCategoriaEspecifica)
        );
    }

    protected void assertPersistedCategoriaEspecificaToMatchUpdatableProperties(CategoriaEspecifica expectedCategoriaEspecifica) {
        assertCategoriaEspecificaAllUpdatablePropertiesEquals(
            expectedCategoriaEspecifica,
            getPersistedCategoriaEspecifica(expectedCategoriaEspecifica)
        );
    }
}
