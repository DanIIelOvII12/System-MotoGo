package com.mycompany.motogo.web.rest;

import static com.mycompany.motogo.domain.TiendaAsserts.*;
import static com.mycompany.motogo.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.motogo.IntegrationTest;
import com.mycompany.motogo.domain.Cliente;
import com.mycompany.motogo.domain.Tienda;
import com.mycompany.motogo.domain.enumeration.Estado;
import com.mycompany.motogo.repository.TiendaRepository;
import com.mycompany.motogo.service.TiendaService;
import com.mycompany.motogo.service.dto.TiendaDTO;
import com.mycompany.motogo.service.mapper.TiendaMapper;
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
 * Integration tests for the {@link TiendaResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class TiendaResourceIT {

    private static final String DEFAULT_NOM_TIENDA = "AAAAAAAAAA";
    private static final String UPDATED_NOM_TIENDA = "BBBBBBBBBB";

    private static final String DEFAULT_NIT = "AAAAAAAAAA";
    private static final String UPDATED_NIT = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPCION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPCION = "BBBBBBBBBB";

    private static final byte[] DEFAULT_LOGO_URL = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_LOGO_URL = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_LOGO_URL_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_LOGO_URL_CONTENT_TYPE = "image/png";

    private static final String DEFAULT_TEL_TIENDA = "AAAAAAAAAA";
    private static final String UPDATED_TEL_TIENDA = "BBBBBBBBBB";

    private static final String DEFAULT_CORREO_TIENDA = "AAAAAAAAAA";
    private static final String UPDATED_CORREO_TIENDA = "BBBBBBBBBB";

    private static final String DEFAULT_DIRECCION_TIENDA = "AAAAAAAAAA";
    private static final String UPDATED_DIRECCION_TIENDA = "BBBBBBBBBB";

    private static final String DEFAULT_CIUDAD_TIENDA = "AAAAAAAAAA";
    private static final String UPDATED_CIUDAD_TIENDA = "BBBBBBBBBB";

    private static final String DEFAULT_DEPARTAMENTO_TIENDA = "AAAAAAAAAA";
    private static final String UPDATED_DEPARTAMENTO_TIENDA = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_FECHA_SOLICITUD = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_FECHA_SOLICITUD = LocalDate.parse("2023-12-06");

    private static final Estado DEFAULT_ESTADO = Estado.ACTIVO;
    private static final Estado UPDATED_ESTADO = Estado.INACTIVO;

    private static final String ENTITY_API_URL = "/api/tiendas";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TiendaRepository tiendaRepository;

    @Mock
    private TiendaRepository tiendaRepositoryMock;

    @Autowired
    private TiendaMapper tiendaMapper;

    @Mock
    private TiendaService tiendaServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTiendaMockMvc;

    private Tienda tienda;

    private Tienda insertedTienda;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Tienda createEntity(EntityManager em) {
        Tienda tienda = new Tienda()
            .nomTienda(DEFAULT_NOM_TIENDA)
            .nit(DEFAULT_NIT)
            .descripcion(DEFAULT_DESCRIPCION)
            .logoUrl(DEFAULT_LOGO_URL)
            .logoUrlContentType(DEFAULT_LOGO_URL_CONTENT_TYPE)
            .telTienda(DEFAULT_TEL_TIENDA)
            .correoTienda(DEFAULT_CORREO_TIENDA)
            .direccionTienda(DEFAULT_DIRECCION_TIENDA)
            .ciudadTienda(DEFAULT_CIUDAD_TIENDA)
            .departamentoTienda(DEFAULT_DEPARTAMENTO_TIENDA)
            .fechaSolicitud(DEFAULT_FECHA_SOLICITUD)
            .estado(DEFAULT_ESTADO);
        // Add required entity
        Cliente cliente;
        if (TestUtil.findAll(em, Cliente.class).isEmpty()) {
            cliente = ClienteResourceIT.createEntity(em);
            em.persist(cliente);
            em.flush();
        } else {
            cliente = TestUtil.findAll(em, Cliente.class).getFirst();
        }
        tienda.setCliente(cliente);
        return tienda;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Tienda createUpdatedEntity(EntityManager em) {
        Tienda updatedTienda = new Tienda()
            .nomTienda(UPDATED_NOM_TIENDA)
            .nit(UPDATED_NIT)
            .descripcion(UPDATED_DESCRIPCION)
            .logoUrl(UPDATED_LOGO_URL)
            .logoUrlContentType(UPDATED_LOGO_URL_CONTENT_TYPE)
            .telTienda(UPDATED_TEL_TIENDA)
            .correoTienda(UPDATED_CORREO_TIENDA)
            .direccionTienda(UPDATED_DIRECCION_TIENDA)
            .ciudadTienda(UPDATED_CIUDAD_TIENDA)
            .departamentoTienda(UPDATED_DEPARTAMENTO_TIENDA)
            .fechaSolicitud(UPDATED_FECHA_SOLICITUD)
            .estado(UPDATED_ESTADO);
        // Add required entity
        Cliente cliente;
        if (TestUtil.findAll(em, Cliente.class).isEmpty()) {
            cliente = ClienteResourceIT.createUpdatedEntity(em);
            em.persist(cliente);
            em.flush();
        } else {
            cliente = TestUtil.findAll(em, Cliente.class).getFirst();
        }
        updatedTienda.setCliente(cliente);
        return updatedTienda;
    }

    @BeforeEach
    void initTest() {
        tienda = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedTienda != null) {
            tiendaRepository.delete(insertedTienda);
            insertedTienda = null;
        }
    }

    @Test
    @Transactional
    void createTienda() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Tienda
        TiendaDTO tiendaDTO = tiendaMapper.toDto(tienda);
        var returnedTiendaDTO = om.readValue(
            restTiendaMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tiendaDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TiendaDTO.class
        );

        // Validate the Tienda in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedTienda = tiendaMapper.toEntity(returnedTiendaDTO);
        assertTiendaUpdatableFieldsEquals(returnedTienda, getPersistedTienda(returnedTienda));

        insertedTienda = returnedTienda;
    }

    @Test
    @Transactional
    void createTiendaWithExistingId() throws Exception {
        // Create the Tienda with an existing ID
        tienda.setId(1L);
        TiendaDTO tiendaDTO = tiendaMapper.toDto(tienda);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTiendaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tiendaDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Tienda in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkNomTiendaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tienda.setNomTienda(null);

        // Create the Tienda, which fails.
        TiendaDTO tiendaDTO = tiendaMapper.toDto(tienda);

        restTiendaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tiendaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkNitIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tienda.setNit(null);

        // Create the Tienda, which fails.
        TiendaDTO tiendaDTO = tiendaMapper.toDto(tienda);

        restTiendaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tiendaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTelTiendaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tienda.setTelTienda(null);

        // Create the Tienda, which fails.
        TiendaDTO tiendaDTO = tiendaMapper.toDto(tienda);

        restTiendaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tiendaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkCorreoTiendaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tienda.setCorreoTienda(null);

        // Create the Tienda, which fails.
        TiendaDTO tiendaDTO = tiendaMapper.toDto(tienda);

        restTiendaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tiendaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDireccionTiendaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tienda.setDireccionTienda(null);

        // Create the Tienda, which fails.
        TiendaDTO tiendaDTO = tiendaMapper.toDto(tienda);

        restTiendaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tiendaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkCiudadTiendaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tienda.setCiudadTienda(null);

        // Create the Tienda, which fails.
        TiendaDTO tiendaDTO = tiendaMapper.toDto(tienda);

        restTiendaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tiendaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDepartamentoTiendaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tienda.setDepartamentoTienda(null);

        // Create the Tienda, which fails.
        TiendaDTO tiendaDTO = tiendaMapper.toDto(tienda);

        restTiendaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tiendaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEstadoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tienda.setEstado(null);

        // Create the Tienda, which fails.
        TiendaDTO tiendaDTO = tiendaMapper.toDto(tienda);

        restTiendaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tiendaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllTiendas() throws Exception {
        // Initialize the database
        insertedTienda = tiendaRepository.saveAndFlush(tienda);

        // Get all the tiendaList
        restTiendaMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(tienda.getId().intValue())))
            .andExpect(jsonPath("$.[*].nomTienda").value(hasItem(DEFAULT_NOM_TIENDA)))
            .andExpect(jsonPath("$.[*].nit").value(hasItem(DEFAULT_NIT)))
            .andExpect(jsonPath("$.[*].descripcion").value(hasItem(DEFAULT_DESCRIPCION)))
            .andExpect(jsonPath("$.[*].logoUrlContentType").value(hasItem(DEFAULT_LOGO_URL_CONTENT_TYPE)))
            .andExpect(jsonPath("$.[*].logoUrl").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_LOGO_URL))))
            .andExpect(jsonPath("$.[*].telTienda").value(hasItem(DEFAULT_TEL_TIENDA)))
            .andExpect(jsonPath("$.[*].correoTienda").value(hasItem(DEFAULT_CORREO_TIENDA)))
            .andExpect(jsonPath("$.[*].direccionTienda").value(hasItem(DEFAULT_DIRECCION_TIENDA)))
            .andExpect(jsonPath("$.[*].ciudadTienda").value(hasItem(DEFAULT_CIUDAD_TIENDA)))
            .andExpect(jsonPath("$.[*].departamentoTienda").value(hasItem(DEFAULT_DEPARTAMENTO_TIENDA)))
            .andExpect(jsonPath("$.[*].fechaSolicitud").value(hasItem(DEFAULT_FECHA_SOLICITUD.toString())))
            .andExpect(jsonPath("$.[*].estado").value(hasItem(DEFAULT_ESTADO.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTiendasWithEagerRelationshipsIsEnabled() throws Exception {
        when(tiendaServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restTiendaMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(tiendaServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTiendasWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(tiendaServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restTiendaMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(tiendaRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getTienda() throws Exception {
        // Initialize the database
        insertedTienda = tiendaRepository.saveAndFlush(tienda);

        // Get the tienda
        restTiendaMockMvc
            .perform(get(ENTITY_API_URL_ID, tienda.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(tienda.getId().intValue()))
            .andExpect(jsonPath("$.nomTienda").value(DEFAULT_NOM_TIENDA))
            .andExpect(jsonPath("$.nit").value(DEFAULT_NIT))
            .andExpect(jsonPath("$.descripcion").value(DEFAULT_DESCRIPCION))
            .andExpect(jsonPath("$.logoUrlContentType").value(DEFAULT_LOGO_URL_CONTENT_TYPE))
            .andExpect(jsonPath("$.logoUrl").value(Base64.getEncoder().encodeToString(DEFAULT_LOGO_URL)))
            .andExpect(jsonPath("$.telTienda").value(DEFAULT_TEL_TIENDA))
            .andExpect(jsonPath("$.correoTienda").value(DEFAULT_CORREO_TIENDA))
            .andExpect(jsonPath("$.direccionTienda").value(DEFAULT_DIRECCION_TIENDA))
            .andExpect(jsonPath("$.ciudadTienda").value(DEFAULT_CIUDAD_TIENDA))
            .andExpect(jsonPath("$.departamentoTienda").value(DEFAULT_DEPARTAMENTO_TIENDA))
            .andExpect(jsonPath("$.fechaSolicitud").value(DEFAULT_FECHA_SOLICITUD.toString()))
            .andExpect(jsonPath("$.estado").value(DEFAULT_ESTADO.toString()));
    }

    @Test
    @Transactional
    void getNonExistingTienda() throws Exception {
        // Get the tienda
        restTiendaMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTienda() throws Exception {
        // Initialize the database
        insertedTienda = tiendaRepository.saveAndFlush(tienda);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tienda
        Tienda updatedTienda = tiendaRepository.findById(tienda.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTienda are not directly saved in db
        em.detach(updatedTienda);
        updatedTienda
            .nomTienda(UPDATED_NOM_TIENDA)
            .nit(UPDATED_NIT)
            .descripcion(UPDATED_DESCRIPCION)
            .logoUrl(UPDATED_LOGO_URL)
            .logoUrlContentType(UPDATED_LOGO_URL_CONTENT_TYPE)
            .telTienda(UPDATED_TEL_TIENDA)
            .correoTienda(UPDATED_CORREO_TIENDA)
            .direccionTienda(UPDATED_DIRECCION_TIENDA)
            .ciudadTienda(UPDATED_CIUDAD_TIENDA)
            .departamentoTienda(UPDATED_DEPARTAMENTO_TIENDA)
            .fechaSolicitud(UPDATED_FECHA_SOLICITUD)
            .estado(UPDATED_ESTADO);
        TiendaDTO tiendaDTO = tiendaMapper.toDto(updatedTienda);

        restTiendaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, tiendaDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tiendaDTO))
            )
            .andExpect(status().isOk());

        // Validate the Tienda in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTiendaToMatchAllProperties(updatedTienda);
    }

    @Test
    @Transactional
    void putNonExistingTienda() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tienda.setId(longCount.incrementAndGet());

        // Create the Tienda
        TiendaDTO tiendaDTO = tiendaMapper.toDto(tienda);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTiendaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, tiendaDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tiendaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Tienda in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTienda() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tienda.setId(longCount.incrementAndGet());

        // Create the Tienda
        TiendaDTO tiendaDTO = tiendaMapper.toDto(tienda);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTiendaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tiendaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Tienda in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTienda() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tienda.setId(longCount.incrementAndGet());

        // Create the Tienda
        TiendaDTO tiendaDTO = tiendaMapper.toDto(tienda);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTiendaMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tiendaDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Tienda in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTiendaWithPatch() throws Exception {
        // Initialize the database
        insertedTienda = tiendaRepository.saveAndFlush(tienda);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tienda using partial update
        Tienda partialUpdatedTienda = new Tienda();
        partialUpdatedTienda.setId(tienda.getId());

        partialUpdatedTienda
            .nomTienda(UPDATED_NOM_TIENDA)
            .descripcion(UPDATED_DESCRIPCION)
            .logoUrl(UPDATED_LOGO_URL)
            .logoUrlContentType(UPDATED_LOGO_URL_CONTENT_TYPE)
            .telTienda(UPDATED_TEL_TIENDA)
            .direccionTienda(UPDATED_DIRECCION_TIENDA)
            .departamentoTienda(UPDATED_DEPARTAMENTO_TIENDA)
            .estado(UPDATED_ESTADO);

        restTiendaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTienda.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTienda))
            )
            .andExpect(status().isOk());

        // Validate the Tienda in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTiendaUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedTienda, tienda), getPersistedTienda(tienda));
    }

    @Test
    @Transactional
    void fullUpdateTiendaWithPatch() throws Exception {
        // Initialize the database
        insertedTienda = tiendaRepository.saveAndFlush(tienda);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tienda using partial update
        Tienda partialUpdatedTienda = new Tienda();
        partialUpdatedTienda.setId(tienda.getId());

        partialUpdatedTienda
            .nomTienda(UPDATED_NOM_TIENDA)
            .nit(UPDATED_NIT)
            .descripcion(UPDATED_DESCRIPCION)
            .logoUrl(UPDATED_LOGO_URL)
            .logoUrlContentType(UPDATED_LOGO_URL_CONTENT_TYPE)
            .telTienda(UPDATED_TEL_TIENDA)
            .correoTienda(UPDATED_CORREO_TIENDA)
            .direccionTienda(UPDATED_DIRECCION_TIENDA)
            .ciudadTienda(UPDATED_CIUDAD_TIENDA)
            .departamentoTienda(UPDATED_DEPARTAMENTO_TIENDA)
            .fechaSolicitud(UPDATED_FECHA_SOLICITUD)
            .estado(UPDATED_ESTADO);

        restTiendaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTienda.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTienda))
            )
            .andExpect(status().isOk());

        // Validate the Tienda in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTiendaUpdatableFieldsEquals(partialUpdatedTienda, getPersistedTienda(partialUpdatedTienda));
    }

    @Test
    @Transactional
    void patchNonExistingTienda() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tienda.setId(longCount.incrementAndGet());

        // Create the Tienda
        TiendaDTO tiendaDTO = tiendaMapper.toDto(tienda);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTiendaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, tiendaDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(tiendaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Tienda in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTienda() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tienda.setId(longCount.incrementAndGet());

        // Create the Tienda
        TiendaDTO tiendaDTO = tiendaMapper.toDto(tienda);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTiendaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(tiendaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Tienda in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTienda() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tienda.setId(longCount.incrementAndGet());

        // Create the Tienda
        TiendaDTO tiendaDTO = tiendaMapper.toDto(tienda);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTiendaMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(tiendaDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Tienda in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTienda() throws Exception {
        // Initialize the database
        insertedTienda = tiendaRepository.saveAndFlush(tienda);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the tienda
        restTiendaMockMvc
            .perform(delete(ENTITY_API_URL_ID, tienda.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return tiendaRepository.count();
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

    protected Tienda getPersistedTienda(Tienda tienda) {
        return tiendaRepository.findById(tienda.getId()).orElseThrow();
    }

    protected void assertPersistedTiendaToMatchAllProperties(Tienda expectedTienda) {
        assertTiendaAllPropertiesEquals(expectedTienda, getPersistedTienda(expectedTienda));
    }

    protected void assertPersistedTiendaToMatchUpdatableProperties(Tienda expectedTienda) {
        assertTiendaAllUpdatablePropertiesEquals(expectedTienda, getPersistedTienda(expectedTienda));
    }
}
