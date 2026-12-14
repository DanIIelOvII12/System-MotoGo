package com.mycompany.motogo.web.rest;

import static com.mycompany.motogo.domain.RepartidorAsserts.*;
import static com.mycompany.motogo.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.motogo.IntegrationTest;
import com.mycompany.motogo.domain.Cliente;
import com.mycompany.motogo.domain.Repartidor;
import com.mycompany.motogo.domain.enumeration.Estado;
import com.mycompany.motogo.repository.RepartidorRepository;
import com.mycompany.motogo.service.RepartidorService;
import com.mycompany.motogo.service.dto.RepartidorDTO;
import com.mycompany.motogo.service.mapper.RepartidorMapper;
import jakarta.persistence.EntityManager;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Base64;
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
 * Integration tests for the {@link RepartidorResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class RepartidorResourceIT {

    private static final String DEFAULT_NUM_LICENCIA = "AAAAAAAAAA";
    private static final String UPDATED_NUM_LICENCIA = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_FECHA_EXPEDICION_LICENCIA = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_FECHA_EXPEDICION_LICENCIA = LocalDate.parse("2023-12-06");

    private static final LocalDate DEFAULT_FECHA_VENCIMIENTO_LICENCIA = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_FECHA_VENCIMIENTO_LICENCIA = LocalDate.parse("2023-12-06");

    private static final byte[] DEFAULT_LICENCIA_URL = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_LICENCIA_URL = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_LICENCIA_URL_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_LICENCIA_URL_CONTENT_TYPE = "image/png";

    private static final LocalDate DEFAULT_FECHA_SOLICITUD = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_FECHA_SOLICITUD = LocalDate.parse("2023-12-06");

    private static final LocalDate DEFAULT_FECHA_APROBACION = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_FECHA_APROBACION = LocalDate.parse("2023-12-06");

    private static final Estado DEFAULT_ESTADO = Estado.ACTIVO;
    private static final Estado UPDATED_ESTADO = Estado.INACTIVO;

    private static final String DEFAULT_OBSERVACION = "AAAAAAAAAA";
    private static final String UPDATED_OBSERVACION = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/repartidors";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private RepartidorRepository repartidorRepository;

    @Mock
    private RepartidorRepository repartidorRepositoryMock;

    @Autowired
    private RepartidorMapper repartidorMapper;

    @Mock
    private RepartidorService repartidorServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restRepartidorMockMvc;

    private Repartidor repartidor;

    private Repartidor insertedRepartidor;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Repartidor createEntity(EntityManager em) {
        Repartidor repartidor = new Repartidor()
            .numLicencia(DEFAULT_NUM_LICENCIA)
            .fechaExpedicionLicencia(DEFAULT_FECHA_EXPEDICION_LICENCIA)
            .fechaVencimientoLicencia(DEFAULT_FECHA_VENCIMIENTO_LICENCIA)
            .licenciaUrl(DEFAULT_LICENCIA_URL)
            .licenciaUrlContentType(DEFAULT_LICENCIA_URL_CONTENT_TYPE)
            .fechaSolicitud(DEFAULT_FECHA_SOLICITUD)
            .fechaAprobacion(DEFAULT_FECHA_APROBACION)
            .estado(DEFAULT_ESTADO)
            .observacion(DEFAULT_OBSERVACION);
        // Add required entity
        Cliente cliente;
        if (TestUtil.findAll(em, Cliente.class).isEmpty()) {
            cliente = ClienteResourceIT.createEntity(em);
            em.persist(cliente);
            em.flush();
        } else {
            cliente = TestUtil.findAll(em, Cliente.class).getFirst();
        }
        repartidor.setCliente(cliente);
        return repartidor;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Repartidor createUpdatedEntity(EntityManager em) {
        Repartidor updatedRepartidor = new Repartidor()
            .numLicencia(UPDATED_NUM_LICENCIA)
            .fechaExpedicionLicencia(UPDATED_FECHA_EXPEDICION_LICENCIA)
            .fechaVencimientoLicencia(UPDATED_FECHA_VENCIMIENTO_LICENCIA)
            .licenciaUrl(UPDATED_LICENCIA_URL)
            .licenciaUrlContentType(UPDATED_LICENCIA_URL_CONTENT_TYPE)
            .fechaSolicitud(UPDATED_FECHA_SOLICITUD)
            .fechaAprobacion(UPDATED_FECHA_APROBACION)
            .estado(UPDATED_ESTADO)
            .observacion(UPDATED_OBSERVACION);
        // Add required entity
        Cliente cliente;
        if (TestUtil.findAll(em, Cliente.class).isEmpty()) {
            cliente = ClienteResourceIT.createUpdatedEntity(em);
            em.persist(cliente);
            em.flush();
        } else {
            cliente = TestUtil.findAll(em, Cliente.class).getFirst();
        }
        updatedRepartidor.setCliente(cliente);
        return updatedRepartidor;
    }

    @BeforeEach
    void initTest() {
        repartidor = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedRepartidor != null) {
            repartidorRepository.delete(insertedRepartidor);
            insertedRepartidor = null;
        }
    }

    @Test
    @Transactional
    void createRepartidor() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Repartidor
        RepartidorDTO repartidorDTO = repartidorMapper.toDto(repartidor);
        var returnedRepartidorDTO = om.readValue(
            restRepartidorMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(repartidorDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            RepartidorDTO.class
        );

        // Validate the Repartidor in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedRepartidor = repartidorMapper.toEntity(returnedRepartidorDTO);
        assertRepartidorUpdatableFieldsEquals(returnedRepartidor, getPersistedRepartidor(returnedRepartidor));

        insertedRepartidor = returnedRepartidor;
    }

    @Test
    @Transactional
    void createRepartidorWithExistingId() throws Exception {
        // Create the Repartidor with an existing ID
        repartidor.setId(1L);
        RepartidorDTO repartidorDTO = repartidorMapper.toDto(repartidor);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restRepartidorMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(repartidorDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Repartidor in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkNumLicenciaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        repartidor.setNumLicencia(null);

        // Create the Repartidor, which fails.
        RepartidorDTO repartidorDTO = repartidorMapper.toDto(repartidor);

        restRepartidorMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(repartidorDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFechaExpedicionLicenciaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        repartidor.setFechaExpedicionLicencia(null);

        // Create the Repartidor, which fails.
        RepartidorDTO repartidorDTO = repartidorMapper.toDto(repartidor);

        restRepartidorMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(repartidorDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFechaVencimientoLicenciaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        repartidor.setFechaVencimientoLicencia(null);

        // Create the Repartidor, which fails.
        RepartidorDTO repartidorDTO = repartidorMapper.toDto(repartidor);

        restRepartidorMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(repartidorDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEstadoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        repartidor.setEstado(null);

        // Create the Repartidor, which fails.
        RepartidorDTO repartidorDTO = repartidorMapper.toDto(repartidor);

        restRepartidorMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(repartidorDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllRepartidors() throws Exception {
        // Initialize the database
        insertedRepartidor = repartidorRepository.saveAndFlush(repartidor);

        // Get all the repartidorList
        restRepartidorMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(repartidor.getId().intValue())))
            .andExpect(jsonPath("$.[*].numLicencia").value(hasItem(DEFAULT_NUM_LICENCIA)))
            .andExpect(jsonPath("$.[*].fechaExpedicionLicencia").value(hasItem(DEFAULT_FECHA_EXPEDICION_LICENCIA.toString())))
            .andExpect(jsonPath("$.[*].fechaVencimientoLicencia").value(hasItem(DEFAULT_FECHA_VENCIMIENTO_LICENCIA.toString())))
            .andExpect(jsonPath("$.[*].licenciaUrlContentType").value(hasItem(DEFAULT_LICENCIA_URL_CONTENT_TYPE)))
            .andExpect(jsonPath("$.[*].licenciaUrl").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_LICENCIA_URL))))
            .andExpect(jsonPath("$.[*].fechaSolicitud").value(hasItem(DEFAULT_FECHA_SOLICITUD.toString())))
            .andExpect(jsonPath("$.[*].fechaAprobacion").value(hasItem(DEFAULT_FECHA_APROBACION.toString())))
            .andExpect(jsonPath("$.[*].estado").value(hasItem(DEFAULT_ESTADO.toString())))
            .andExpect(jsonPath("$.[*].observacion").value(hasItem(DEFAULT_OBSERVACION)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllRepartidorsWithEagerRelationshipsIsEnabled() throws Exception {
        when(repartidorServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restRepartidorMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(repartidorServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllRepartidorsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(repartidorServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restRepartidorMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(repartidorRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getRepartidor() throws Exception {
        // Initialize the database
        insertedRepartidor = repartidorRepository.saveAndFlush(repartidor);

        // Get the repartidor
        restRepartidorMockMvc
            .perform(get(ENTITY_API_URL_ID, repartidor.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(repartidor.getId().intValue()))
            .andExpect(jsonPath("$.numLicencia").value(DEFAULT_NUM_LICENCIA))
            .andExpect(jsonPath("$.fechaExpedicionLicencia").value(DEFAULT_FECHA_EXPEDICION_LICENCIA.toString()))
            .andExpect(jsonPath("$.fechaVencimientoLicencia").value(DEFAULT_FECHA_VENCIMIENTO_LICENCIA.toString()))
            .andExpect(jsonPath("$.licenciaUrlContentType").value(DEFAULT_LICENCIA_URL_CONTENT_TYPE))
            .andExpect(jsonPath("$.licenciaUrl").value(Base64.getEncoder().encodeToString(DEFAULT_LICENCIA_URL)))
            .andExpect(jsonPath("$.fechaSolicitud").value(DEFAULT_FECHA_SOLICITUD.toString()))
            .andExpect(jsonPath("$.fechaAprobacion").value(DEFAULT_FECHA_APROBACION.toString()))
            .andExpect(jsonPath("$.estado").value(DEFAULT_ESTADO.toString()))
            .andExpect(jsonPath("$.observacion").value(DEFAULT_OBSERVACION));
    }

    @Test
    @Transactional
    void getNonExistingRepartidor() throws Exception {
        // Get the repartidor
        restRepartidorMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingRepartidor() throws Exception {
        // Initialize the database
        insertedRepartidor = repartidorRepository.saveAndFlush(repartidor);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the repartidor
        Repartidor updatedRepartidor = repartidorRepository.findById(repartidor.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedRepartidor are not directly saved in db
        em.detach(updatedRepartidor);
        updatedRepartidor
            .numLicencia(UPDATED_NUM_LICENCIA)
            .fechaExpedicionLicencia(UPDATED_FECHA_EXPEDICION_LICENCIA)
            .fechaVencimientoLicencia(UPDATED_FECHA_VENCIMIENTO_LICENCIA)
            .licenciaUrl(UPDATED_LICENCIA_URL)
            .licenciaUrlContentType(UPDATED_LICENCIA_URL_CONTENT_TYPE)
            .fechaSolicitud(UPDATED_FECHA_SOLICITUD)
            .fechaAprobacion(UPDATED_FECHA_APROBACION)
            .estado(UPDATED_ESTADO)
            .observacion(UPDATED_OBSERVACION);
        RepartidorDTO repartidorDTO = repartidorMapper.toDto(updatedRepartidor);

        restRepartidorMockMvc
            .perform(
                put(ENTITY_API_URL_ID, repartidorDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(repartidorDTO))
            )
            .andExpect(status().isOk());

        // Validate the Repartidor in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedRepartidorToMatchAllProperties(updatedRepartidor);
    }

    @Test
    @Transactional
    void putNonExistingRepartidor() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        repartidor.setId(longCount.incrementAndGet());

        // Create the Repartidor
        RepartidorDTO repartidorDTO = repartidorMapper.toDto(repartidor);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restRepartidorMockMvc
            .perform(
                put(ENTITY_API_URL_ID, repartidorDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(repartidorDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Repartidor in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchRepartidor() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        repartidor.setId(longCount.incrementAndGet());

        // Create the Repartidor
        RepartidorDTO repartidorDTO = repartidorMapper.toDto(repartidor);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRepartidorMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(repartidorDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Repartidor in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamRepartidor() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        repartidor.setId(longCount.incrementAndGet());

        // Create the Repartidor
        RepartidorDTO repartidorDTO = repartidorMapper.toDto(repartidor);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRepartidorMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(repartidorDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Repartidor in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateRepartidorWithPatch() throws Exception {
        // Initialize the database
        insertedRepartidor = repartidorRepository.saveAndFlush(repartidor);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the repartidor using partial update
        Repartidor partialUpdatedRepartidor = new Repartidor();
        partialUpdatedRepartidor.setId(repartidor.getId());

        partialUpdatedRepartidor
            .numLicencia(UPDATED_NUM_LICENCIA)
            .fechaExpedicionLicencia(UPDATED_FECHA_EXPEDICION_LICENCIA)
            .fechaVencimientoLicencia(UPDATED_FECHA_VENCIMIENTO_LICENCIA)
            .licenciaUrl(UPDATED_LICENCIA_URL)
            .licenciaUrlContentType(UPDATED_LICENCIA_URL_CONTENT_TYPE)
            .fechaSolicitud(UPDATED_FECHA_SOLICITUD)
            .estado(UPDATED_ESTADO);

        restRepartidorMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedRepartidor.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedRepartidor))
            )
            .andExpect(status().isOk());

        // Validate the Repartidor in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertRepartidorUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedRepartidor, repartidor),
            getPersistedRepartidor(repartidor)
        );
    }

    @Test
    @Transactional
    void fullUpdateRepartidorWithPatch() throws Exception {
        // Initialize the database
        insertedRepartidor = repartidorRepository.saveAndFlush(repartidor);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the repartidor using partial update
        Repartidor partialUpdatedRepartidor = new Repartidor();
        partialUpdatedRepartidor.setId(repartidor.getId());

        partialUpdatedRepartidor
            .numLicencia(UPDATED_NUM_LICENCIA)
            .fechaExpedicionLicencia(UPDATED_FECHA_EXPEDICION_LICENCIA)
            .fechaVencimientoLicencia(UPDATED_FECHA_VENCIMIENTO_LICENCIA)
            .licenciaUrl(UPDATED_LICENCIA_URL)
            .licenciaUrlContentType(UPDATED_LICENCIA_URL_CONTENT_TYPE)
            .fechaSolicitud(UPDATED_FECHA_SOLICITUD)
            .fechaAprobacion(UPDATED_FECHA_APROBACION)
            .estado(UPDATED_ESTADO)
            .observacion(UPDATED_OBSERVACION);

        restRepartidorMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedRepartidor.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedRepartidor))
            )
            .andExpect(status().isOk());

        // Validate the Repartidor in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertRepartidorUpdatableFieldsEquals(partialUpdatedRepartidor, getPersistedRepartidor(partialUpdatedRepartidor));
    }

    @Test
    @Transactional
    void patchNonExistingRepartidor() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        repartidor.setId(longCount.incrementAndGet());

        // Create the Repartidor
        RepartidorDTO repartidorDTO = repartidorMapper.toDto(repartidor);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restRepartidorMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, repartidorDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(repartidorDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Repartidor in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchRepartidor() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        repartidor.setId(longCount.incrementAndGet());

        // Create the Repartidor
        RepartidorDTO repartidorDTO = repartidorMapper.toDto(repartidor);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRepartidorMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(repartidorDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Repartidor in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamRepartidor() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        repartidor.setId(longCount.incrementAndGet());

        // Create the Repartidor
        RepartidorDTO repartidorDTO = repartidorMapper.toDto(repartidor);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restRepartidorMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(repartidorDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Repartidor in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteRepartidor() throws Exception {
        // Initialize the database
        insertedRepartidor = repartidorRepository.saveAndFlush(repartidor);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the repartidor
        restRepartidorMockMvc
            .perform(delete(ENTITY_API_URL_ID, repartidor.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return repartidorRepository.count();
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

    protected Repartidor getPersistedRepartidor(Repartidor repartidor) {
        return repartidorRepository.findById(repartidor.getId()).orElseThrow();
    }

    protected void assertPersistedRepartidorToMatchAllProperties(Repartidor expectedRepartidor) {
        assertRepartidorAllPropertiesEquals(expectedRepartidor, getPersistedRepartidor(expectedRepartidor));
    }

    protected void assertPersistedRepartidorToMatchUpdatableProperties(Repartidor expectedRepartidor) {
        assertRepartidorAllUpdatablePropertiesEquals(expectedRepartidor, getPersistedRepartidor(expectedRepartidor));
    }
}
