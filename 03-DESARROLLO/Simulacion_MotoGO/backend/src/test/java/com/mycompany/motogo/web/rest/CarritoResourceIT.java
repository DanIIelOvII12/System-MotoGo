package com.mycompany.motogo.web.rest;

import static com.mycompany.motogo.domain.CarritoAsserts.*;
import static com.mycompany.motogo.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.motogo.IntegrationTest;
import com.mycompany.motogo.domain.Carrito;
import com.mycompany.motogo.domain.Cliente;
import com.mycompany.motogo.repository.CarritoRepository;
import com.mycompany.motogo.service.CarritoService;
import com.mycompany.motogo.service.dto.CarritoDTO;
import com.mycompany.motogo.service.mapper.CarritoMapper;
import jakarta.persistence.EntityManager;
import java.time.LocalDate;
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
 * Integration tests for the {@link CarritoResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class CarritoResourceIT {

    private static final LocalDate DEFAULT_FECHA_ACTUALIZACION = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_FECHA_ACTUALIZACION = LocalDate.parse("2023-12-06");

    private static final String ENTITY_API_URL = "/api/carritos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private CarritoRepository carritoRepository;

    @Mock
    private CarritoRepository carritoRepositoryMock;

    @Autowired
    private CarritoMapper carritoMapper;

    @Mock
    private CarritoService carritoServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restCarritoMockMvc;

    private Carrito carrito;

    private Carrito insertedCarrito;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Carrito createEntity(EntityManager em) {
        Carrito carrito = new Carrito().fechaActualizacion(DEFAULT_FECHA_ACTUALIZACION);
        // Add required entity
        Cliente cliente;
        if (TestUtil.findAll(em, Cliente.class).isEmpty()) {
            cliente = ClienteResourceIT.createEntity(em);
            em.persist(cliente);
            em.flush();
        } else {
            cliente = TestUtil.findAll(em, Cliente.class).getFirst();
        }
        carrito.setCliente(cliente);
        return carrito;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Carrito createUpdatedEntity(EntityManager em) {
        Carrito updatedCarrito = new Carrito().fechaActualizacion(UPDATED_FECHA_ACTUALIZACION);
        // Add required entity
        Cliente cliente;
        if (TestUtil.findAll(em, Cliente.class).isEmpty()) {
            cliente = ClienteResourceIT.createUpdatedEntity(em);
            em.persist(cliente);
            em.flush();
        } else {
            cliente = TestUtil.findAll(em, Cliente.class).getFirst();
        }
        updatedCarrito.setCliente(cliente);
        return updatedCarrito;
    }

    @BeforeEach
    void initTest() {
        carrito = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedCarrito != null) {
            carritoRepository.delete(insertedCarrito);
            insertedCarrito = null;
        }
    }

    @Test
    @Transactional
    void createCarrito() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Carrito
        CarritoDTO carritoDTO = carritoMapper.toDto(carrito);
        var returnedCarritoDTO = om.readValue(
            restCarritoMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(carritoDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            CarritoDTO.class
        );

        // Validate the Carrito in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedCarrito = carritoMapper.toEntity(returnedCarritoDTO);
        assertCarritoUpdatableFieldsEquals(returnedCarrito, getPersistedCarrito(returnedCarrito));

        insertedCarrito = returnedCarrito;
    }

    @Test
    @Transactional
    void createCarritoWithExistingId() throws Exception {
        // Create the Carrito with an existing ID
        carrito.setId(1L);
        CarritoDTO carritoDTO = carritoMapper.toDto(carrito);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restCarritoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(carritoDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Carrito in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllCarritos() throws Exception {
        // Initialize the database
        insertedCarrito = carritoRepository.saveAndFlush(carrito);

        // Get all the carritoList
        restCarritoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(carrito.getId().intValue())))
            .andExpect(jsonPath("$.[*].fechaActualizacion").value(hasItem(DEFAULT_FECHA_ACTUALIZACION.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllCarritosWithEagerRelationshipsIsEnabled() throws Exception {
        when(carritoServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restCarritoMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(carritoServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllCarritosWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(carritoServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restCarritoMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(carritoRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getCarrito() throws Exception {
        // Initialize the database
        insertedCarrito = carritoRepository.saveAndFlush(carrito);

        // Get the carrito
        restCarritoMockMvc
            .perform(get(ENTITY_API_URL_ID, carrito.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(carrito.getId().intValue()))
            .andExpect(jsonPath("$.fechaActualizacion").value(DEFAULT_FECHA_ACTUALIZACION.toString()));
    }

    @Test
    @Transactional
    void getNonExistingCarrito() throws Exception {
        // Get the carrito
        restCarritoMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingCarrito() throws Exception {
        // Initialize the database
        insertedCarrito = carritoRepository.saveAndFlush(carrito);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the carrito
        Carrito updatedCarrito = carritoRepository.findById(carrito.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedCarrito are not directly saved in db
        em.detach(updatedCarrito);
        updatedCarrito.fechaActualizacion(UPDATED_FECHA_ACTUALIZACION);
        CarritoDTO carritoDTO = carritoMapper.toDto(updatedCarrito);

        restCarritoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, carritoDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(carritoDTO))
            )
            .andExpect(status().isOk());

        // Validate the Carrito in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedCarritoToMatchAllProperties(updatedCarrito);
    }

    @Test
    @Transactional
    void putNonExistingCarrito() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        carrito.setId(longCount.incrementAndGet());

        // Create the Carrito
        CarritoDTO carritoDTO = carritoMapper.toDto(carrito);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCarritoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, carritoDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(carritoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Carrito in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchCarrito() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        carrito.setId(longCount.incrementAndGet());

        // Create the Carrito
        CarritoDTO carritoDTO = carritoMapper.toDto(carrito);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCarritoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(carritoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Carrito in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamCarrito() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        carrito.setId(longCount.incrementAndGet());

        // Create the Carrito
        CarritoDTO carritoDTO = carritoMapper.toDto(carrito);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCarritoMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(carritoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Carrito in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateCarritoWithPatch() throws Exception {
        // Initialize the database
        insertedCarrito = carritoRepository.saveAndFlush(carrito);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the carrito using partial update
        Carrito partialUpdatedCarrito = new Carrito();
        partialUpdatedCarrito.setId(carrito.getId());

        partialUpdatedCarrito.fechaActualizacion(UPDATED_FECHA_ACTUALIZACION);

        restCarritoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCarrito.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCarrito))
            )
            .andExpect(status().isOk());

        // Validate the Carrito in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCarritoUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedCarrito, carrito), getPersistedCarrito(carrito));
    }

    @Test
    @Transactional
    void fullUpdateCarritoWithPatch() throws Exception {
        // Initialize the database
        insertedCarrito = carritoRepository.saveAndFlush(carrito);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the carrito using partial update
        Carrito partialUpdatedCarrito = new Carrito();
        partialUpdatedCarrito.setId(carrito.getId());

        partialUpdatedCarrito.fechaActualizacion(UPDATED_FECHA_ACTUALIZACION);

        restCarritoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCarrito.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCarrito))
            )
            .andExpect(status().isOk());

        // Validate the Carrito in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCarritoUpdatableFieldsEquals(partialUpdatedCarrito, getPersistedCarrito(partialUpdatedCarrito));
    }

    @Test
    @Transactional
    void patchNonExistingCarrito() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        carrito.setId(longCount.incrementAndGet());

        // Create the Carrito
        CarritoDTO carritoDTO = carritoMapper.toDto(carrito);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCarritoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, carritoDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(carritoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Carrito in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchCarrito() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        carrito.setId(longCount.incrementAndGet());

        // Create the Carrito
        CarritoDTO carritoDTO = carritoMapper.toDto(carrito);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCarritoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(carritoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Carrito in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamCarrito() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        carrito.setId(longCount.incrementAndGet());

        // Create the Carrito
        CarritoDTO carritoDTO = carritoMapper.toDto(carrito);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCarritoMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(carritoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Carrito in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteCarrito() throws Exception {
        // Initialize the database
        insertedCarrito = carritoRepository.saveAndFlush(carrito);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the carrito
        restCarritoMockMvc
            .perform(delete(ENTITY_API_URL_ID, carrito.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return carritoRepository.count();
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

    protected Carrito getPersistedCarrito(Carrito carrito) {
        return carritoRepository.findById(carrito.getId()).orElseThrow();
    }

    protected void assertPersistedCarritoToMatchAllProperties(Carrito expectedCarrito) {
        assertCarritoAllPropertiesEquals(expectedCarrito, getPersistedCarrito(expectedCarrito));
    }

    protected void assertPersistedCarritoToMatchUpdatableProperties(Carrito expectedCarrito) {
        assertCarritoAllUpdatablePropertiesEquals(expectedCarrito, getPersistedCarrito(expectedCarrito));
    }
}
