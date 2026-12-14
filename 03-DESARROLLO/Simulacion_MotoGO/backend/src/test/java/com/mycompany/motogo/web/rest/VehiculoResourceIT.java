package com.mycompany.motogo.web.rest;

import static com.mycompany.motogo.domain.VehiculoAsserts.*;
import static com.mycompany.motogo.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.motogo.IntegrationTest;
import com.mycompany.motogo.domain.Repartidor;
import com.mycompany.motogo.domain.TipoVehiculo;
import com.mycompany.motogo.domain.Vehiculo;
import com.mycompany.motogo.repository.VehiculoRepository;
import com.mycompany.motogo.service.VehiculoService;
import com.mycompany.motogo.service.dto.VehiculoDTO;
import com.mycompany.motogo.service.mapper.VehiculoMapper;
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
 * Integration tests for the {@link VehiculoResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class VehiculoResourceIT {

    private static final String DEFAULT_PLACA = "AAAAAAAAAA";
    private static final String UPDATED_PLACA = "BBBBBBBBBB";

    private static final String DEFAULT_MARCA = "AAAAAAAAAA";
    private static final String UPDATED_MARCA = "BBBBBBBBBB";

    private static final String DEFAULT_MODELO = "AAAAAAAAAA";
    private static final String UPDATED_MODELO = "BBBBBBBBBB";

    private static final String DEFAULT_COLOR = "AAAAAAAAAA";
    private static final String UPDATED_COLOR = "BBBBBBBBBB";

    private static final Integer DEFAULT_ANIO = 1;
    private static final Integer UPDATED_ANIO = 2;

    private static final byte[] DEFAULT_TARJETA_PROPIEDAD_URL = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_TARJETA_PROPIEDAD_URL = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_TARJETA_PROPIEDAD_URL_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_TARJETA_PROPIEDAD_URL_CONTENT_TYPE = "image/png";

    private static final LocalDate DEFAULT_SOAT_VENCIMIENTO = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_SOAT_VENCIMIENTO = LocalDate.parse("2023-12-06");

    private static final LocalDate DEFAULT_MECANICO_VENCIMIENTO = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_MECANICO_VENCIMIENTO = LocalDate.parse("2023-12-06");

    private static final Boolean DEFAULT_ACTIVO = false;
    private static final Boolean UPDATED_ACTIVO = true;

    private static final LocalDate DEFAULT_FECHA_REGISTRO = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_FECHA_REGISTRO = LocalDate.parse("2023-12-06");

    private static final String ENTITY_API_URL = "/api/vehiculos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private VehiculoRepository vehiculoRepository;

    @Mock
    private VehiculoRepository vehiculoRepositoryMock;

    @Autowired
    private VehiculoMapper vehiculoMapper;

    @Mock
    private VehiculoService vehiculoServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restVehiculoMockMvc;

    private Vehiculo vehiculo;

    private Vehiculo insertedVehiculo;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Vehiculo createEntity(EntityManager em) {
        Vehiculo vehiculo = new Vehiculo()
            .placa(DEFAULT_PLACA)
            .marca(DEFAULT_MARCA)
            .modelo(DEFAULT_MODELO)
            .color(DEFAULT_COLOR)
            .anio(DEFAULT_ANIO)
            .tarjetaPropiedadUrl(DEFAULT_TARJETA_PROPIEDAD_URL)
            .tarjetaPropiedadUrlContentType(DEFAULT_TARJETA_PROPIEDAD_URL_CONTENT_TYPE)
            .soatVencimiento(DEFAULT_SOAT_VENCIMIENTO)
            .mecanicoVencimiento(DEFAULT_MECANICO_VENCIMIENTO)
            .activo(DEFAULT_ACTIVO)
            .fechaRegistro(DEFAULT_FECHA_REGISTRO);
        // Add required entity
        Repartidor repartidor;
        if (TestUtil.findAll(em, Repartidor.class).isEmpty()) {
            repartidor = RepartidorResourceIT.createEntity(em);
            em.persist(repartidor);
            em.flush();
        } else {
            repartidor = TestUtil.findAll(em, Repartidor.class).getFirst();
        }
        vehiculo.setRepartidor(repartidor);
        // Add required entity
        TipoVehiculo tipoVehiculo;
        if (TestUtil.findAll(em, TipoVehiculo.class).isEmpty()) {
            tipoVehiculo = TipoVehiculoResourceIT.createEntity();
            em.persist(tipoVehiculo);
            em.flush();
        } else {
            tipoVehiculo = TestUtil.findAll(em, TipoVehiculo.class).getFirst();
        }
        vehiculo.setTipoVehiculo(tipoVehiculo);
        return vehiculo;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Vehiculo createUpdatedEntity(EntityManager em) {
        Vehiculo updatedVehiculo = new Vehiculo()
            .placa(UPDATED_PLACA)
            .marca(UPDATED_MARCA)
            .modelo(UPDATED_MODELO)
            .color(UPDATED_COLOR)
            .anio(UPDATED_ANIO)
            .tarjetaPropiedadUrl(UPDATED_TARJETA_PROPIEDAD_URL)
            .tarjetaPropiedadUrlContentType(UPDATED_TARJETA_PROPIEDAD_URL_CONTENT_TYPE)
            .soatVencimiento(UPDATED_SOAT_VENCIMIENTO)
            .mecanicoVencimiento(UPDATED_MECANICO_VENCIMIENTO)
            .activo(UPDATED_ACTIVO)
            .fechaRegistro(UPDATED_FECHA_REGISTRO);
        // Add required entity
        Repartidor repartidor;
        if (TestUtil.findAll(em, Repartidor.class).isEmpty()) {
            repartidor = RepartidorResourceIT.createUpdatedEntity(em);
            em.persist(repartidor);
            em.flush();
        } else {
            repartidor = TestUtil.findAll(em, Repartidor.class).getFirst();
        }
        updatedVehiculo.setRepartidor(repartidor);
        // Add required entity
        TipoVehiculo tipoVehiculo;
        if (TestUtil.findAll(em, TipoVehiculo.class).isEmpty()) {
            tipoVehiculo = TipoVehiculoResourceIT.createUpdatedEntity();
            em.persist(tipoVehiculo);
            em.flush();
        } else {
            tipoVehiculo = TestUtil.findAll(em, TipoVehiculo.class).getFirst();
        }
        updatedVehiculo.setTipoVehiculo(tipoVehiculo);
        return updatedVehiculo;
    }

    @BeforeEach
    void initTest() {
        vehiculo = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedVehiculo != null) {
            vehiculoRepository.delete(insertedVehiculo);
            insertedVehiculo = null;
        }
    }

    @Test
    @Transactional
    void createVehiculo() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Vehiculo
        VehiculoDTO vehiculoDTO = vehiculoMapper.toDto(vehiculo);
        var returnedVehiculoDTO = om.readValue(
            restVehiculoMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(vehiculoDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            VehiculoDTO.class
        );

        // Validate the Vehiculo in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedVehiculo = vehiculoMapper.toEntity(returnedVehiculoDTO);
        assertVehiculoUpdatableFieldsEquals(returnedVehiculo, getPersistedVehiculo(returnedVehiculo));

        insertedVehiculo = returnedVehiculo;
    }

    @Test
    @Transactional
    void createVehiculoWithExistingId() throws Exception {
        // Create the Vehiculo with an existing ID
        vehiculo.setId(1L);
        VehiculoDTO vehiculoDTO = vehiculoMapper.toDto(vehiculo);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restVehiculoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(vehiculoDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Vehiculo in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkPlacaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        vehiculo.setPlaca(null);

        // Create the Vehiculo, which fails.
        VehiculoDTO vehiculoDTO = vehiculoMapper.toDto(vehiculo);

        restVehiculoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(vehiculoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkMarcaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        vehiculo.setMarca(null);

        // Create the Vehiculo, which fails.
        VehiculoDTO vehiculoDTO = vehiculoMapper.toDto(vehiculo);

        restVehiculoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(vehiculoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkModeloIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        vehiculo.setModelo(null);

        // Create the Vehiculo, which fails.
        VehiculoDTO vehiculoDTO = vehiculoMapper.toDto(vehiculo);

        restVehiculoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(vehiculoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkColorIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        vehiculo.setColor(null);

        // Create the Vehiculo, which fails.
        VehiculoDTO vehiculoDTO = vehiculoMapper.toDto(vehiculo);

        restVehiculoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(vehiculoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkActivoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        vehiculo.setActivo(null);

        // Create the Vehiculo, which fails.
        VehiculoDTO vehiculoDTO = vehiculoMapper.toDto(vehiculo);

        restVehiculoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(vehiculoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllVehiculos() throws Exception {
        // Initialize the database
        insertedVehiculo = vehiculoRepository.saveAndFlush(vehiculo);

        // Get all the vehiculoList
        restVehiculoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(vehiculo.getId().intValue())))
            .andExpect(jsonPath("$.[*].placa").value(hasItem(DEFAULT_PLACA)))
            .andExpect(jsonPath("$.[*].marca").value(hasItem(DEFAULT_MARCA)))
            .andExpect(jsonPath("$.[*].modelo").value(hasItem(DEFAULT_MODELO)))
            .andExpect(jsonPath("$.[*].color").value(hasItem(DEFAULT_COLOR)))
            .andExpect(jsonPath("$.[*].anio").value(hasItem(DEFAULT_ANIO)))
            .andExpect(jsonPath("$.[*].tarjetaPropiedadUrlContentType").value(hasItem(DEFAULT_TARJETA_PROPIEDAD_URL_CONTENT_TYPE)))
            .andExpect(
                jsonPath("$.[*].tarjetaPropiedadUrl").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_TARJETA_PROPIEDAD_URL)))
            )
            .andExpect(jsonPath("$.[*].soatVencimiento").value(hasItem(DEFAULT_SOAT_VENCIMIENTO.toString())))
            .andExpect(jsonPath("$.[*].mecanicoVencimiento").value(hasItem(DEFAULT_MECANICO_VENCIMIENTO.toString())))
            .andExpect(jsonPath("$.[*].activo").value(hasItem(DEFAULT_ACTIVO)))
            .andExpect(jsonPath("$.[*].fechaRegistro").value(hasItem(DEFAULT_FECHA_REGISTRO.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllVehiculosWithEagerRelationshipsIsEnabled() throws Exception {
        when(vehiculoServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restVehiculoMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(vehiculoServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllVehiculosWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(vehiculoServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restVehiculoMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(vehiculoRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getVehiculo() throws Exception {
        // Initialize the database
        insertedVehiculo = vehiculoRepository.saveAndFlush(vehiculo);

        // Get the vehiculo
        restVehiculoMockMvc
            .perform(get(ENTITY_API_URL_ID, vehiculo.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(vehiculo.getId().intValue()))
            .andExpect(jsonPath("$.placa").value(DEFAULT_PLACA))
            .andExpect(jsonPath("$.marca").value(DEFAULT_MARCA))
            .andExpect(jsonPath("$.modelo").value(DEFAULT_MODELO))
            .andExpect(jsonPath("$.color").value(DEFAULT_COLOR))
            .andExpect(jsonPath("$.anio").value(DEFAULT_ANIO))
            .andExpect(jsonPath("$.tarjetaPropiedadUrlContentType").value(DEFAULT_TARJETA_PROPIEDAD_URL_CONTENT_TYPE))
            .andExpect(jsonPath("$.tarjetaPropiedadUrl").value(Base64.getEncoder().encodeToString(DEFAULT_TARJETA_PROPIEDAD_URL)))
            .andExpect(jsonPath("$.soatVencimiento").value(DEFAULT_SOAT_VENCIMIENTO.toString()))
            .andExpect(jsonPath("$.mecanicoVencimiento").value(DEFAULT_MECANICO_VENCIMIENTO.toString()))
            .andExpect(jsonPath("$.activo").value(DEFAULT_ACTIVO))
            .andExpect(jsonPath("$.fechaRegistro").value(DEFAULT_FECHA_REGISTRO.toString()));
    }

    @Test
    @Transactional
    void getNonExistingVehiculo() throws Exception {
        // Get the vehiculo
        restVehiculoMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingVehiculo() throws Exception {
        // Initialize the database
        insertedVehiculo = vehiculoRepository.saveAndFlush(vehiculo);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the vehiculo
        Vehiculo updatedVehiculo = vehiculoRepository.findById(vehiculo.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedVehiculo are not directly saved in db
        em.detach(updatedVehiculo);
        updatedVehiculo
            .placa(UPDATED_PLACA)
            .marca(UPDATED_MARCA)
            .modelo(UPDATED_MODELO)
            .color(UPDATED_COLOR)
            .anio(UPDATED_ANIO)
            .tarjetaPropiedadUrl(UPDATED_TARJETA_PROPIEDAD_URL)
            .tarjetaPropiedadUrlContentType(UPDATED_TARJETA_PROPIEDAD_URL_CONTENT_TYPE)
            .soatVencimiento(UPDATED_SOAT_VENCIMIENTO)
            .mecanicoVencimiento(UPDATED_MECANICO_VENCIMIENTO)
            .activo(UPDATED_ACTIVO)
            .fechaRegistro(UPDATED_FECHA_REGISTRO);
        VehiculoDTO vehiculoDTO = vehiculoMapper.toDto(updatedVehiculo);

        restVehiculoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, vehiculoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(vehiculoDTO))
            )
            .andExpect(status().isOk());

        // Validate the Vehiculo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedVehiculoToMatchAllProperties(updatedVehiculo);
    }

    @Test
    @Transactional
    void putNonExistingVehiculo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        vehiculo.setId(longCount.incrementAndGet());

        // Create the Vehiculo
        VehiculoDTO vehiculoDTO = vehiculoMapper.toDto(vehiculo);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restVehiculoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, vehiculoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(vehiculoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Vehiculo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchVehiculo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        vehiculo.setId(longCount.incrementAndGet());

        // Create the Vehiculo
        VehiculoDTO vehiculoDTO = vehiculoMapper.toDto(vehiculo);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restVehiculoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(vehiculoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Vehiculo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamVehiculo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        vehiculo.setId(longCount.incrementAndGet());

        // Create the Vehiculo
        VehiculoDTO vehiculoDTO = vehiculoMapper.toDto(vehiculo);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restVehiculoMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(vehiculoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Vehiculo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateVehiculoWithPatch() throws Exception {
        // Initialize the database
        insertedVehiculo = vehiculoRepository.saveAndFlush(vehiculo);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the vehiculo using partial update
        Vehiculo partialUpdatedVehiculo = new Vehiculo();
        partialUpdatedVehiculo.setId(vehiculo.getId());

        partialUpdatedVehiculo
            .placa(UPDATED_PLACA)
            .marca(UPDATED_MARCA)
            .modelo(UPDATED_MODELO)
            .anio(UPDATED_ANIO)
            .soatVencimiento(UPDATED_SOAT_VENCIMIENTO)
            .activo(UPDATED_ACTIVO);

        restVehiculoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedVehiculo.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedVehiculo))
            )
            .andExpect(status().isOk());

        // Validate the Vehiculo in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertVehiculoUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedVehiculo, vehiculo), getPersistedVehiculo(vehiculo));
    }

    @Test
    @Transactional
    void fullUpdateVehiculoWithPatch() throws Exception {
        // Initialize the database
        insertedVehiculo = vehiculoRepository.saveAndFlush(vehiculo);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the vehiculo using partial update
        Vehiculo partialUpdatedVehiculo = new Vehiculo();
        partialUpdatedVehiculo.setId(vehiculo.getId());

        partialUpdatedVehiculo
            .placa(UPDATED_PLACA)
            .marca(UPDATED_MARCA)
            .modelo(UPDATED_MODELO)
            .color(UPDATED_COLOR)
            .anio(UPDATED_ANIO)
            .tarjetaPropiedadUrl(UPDATED_TARJETA_PROPIEDAD_URL)
            .tarjetaPropiedadUrlContentType(UPDATED_TARJETA_PROPIEDAD_URL_CONTENT_TYPE)
            .soatVencimiento(UPDATED_SOAT_VENCIMIENTO)
            .mecanicoVencimiento(UPDATED_MECANICO_VENCIMIENTO)
            .activo(UPDATED_ACTIVO)
            .fechaRegistro(UPDATED_FECHA_REGISTRO);

        restVehiculoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedVehiculo.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedVehiculo))
            )
            .andExpect(status().isOk());

        // Validate the Vehiculo in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertVehiculoUpdatableFieldsEquals(partialUpdatedVehiculo, getPersistedVehiculo(partialUpdatedVehiculo));
    }

    @Test
    @Transactional
    void patchNonExistingVehiculo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        vehiculo.setId(longCount.incrementAndGet());

        // Create the Vehiculo
        VehiculoDTO vehiculoDTO = vehiculoMapper.toDto(vehiculo);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restVehiculoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, vehiculoDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(vehiculoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Vehiculo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchVehiculo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        vehiculo.setId(longCount.incrementAndGet());

        // Create the Vehiculo
        VehiculoDTO vehiculoDTO = vehiculoMapper.toDto(vehiculo);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restVehiculoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(vehiculoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Vehiculo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamVehiculo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        vehiculo.setId(longCount.incrementAndGet());

        // Create the Vehiculo
        VehiculoDTO vehiculoDTO = vehiculoMapper.toDto(vehiculo);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restVehiculoMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(vehiculoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Vehiculo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteVehiculo() throws Exception {
        // Initialize the database
        insertedVehiculo = vehiculoRepository.saveAndFlush(vehiculo);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the vehiculo
        restVehiculoMockMvc
            .perform(delete(ENTITY_API_URL_ID, vehiculo.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return vehiculoRepository.count();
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

    protected Vehiculo getPersistedVehiculo(Vehiculo vehiculo) {
        return vehiculoRepository.findById(vehiculo.getId()).orElseThrow();
    }

    protected void assertPersistedVehiculoToMatchAllProperties(Vehiculo expectedVehiculo) {
        assertVehiculoAllPropertiesEquals(expectedVehiculo, getPersistedVehiculo(expectedVehiculo));
    }

    protected void assertPersistedVehiculoToMatchUpdatableProperties(Vehiculo expectedVehiculo) {
        assertVehiculoAllUpdatablePropertiesEquals(expectedVehiculo, getPersistedVehiculo(expectedVehiculo));
    }
}
