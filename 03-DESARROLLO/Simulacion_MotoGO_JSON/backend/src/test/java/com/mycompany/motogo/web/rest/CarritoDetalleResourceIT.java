package com.mycompany.motogo.web.rest;

import static com.mycompany.motogo.domain.CarritoDetalleAsserts.*;
import static com.mycompany.motogo.web.rest.TestUtil.createUpdateProxyForBean;
import static com.mycompany.motogo.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.motogo.IntegrationTest;
import com.mycompany.motogo.domain.Carrito;
import com.mycompany.motogo.domain.CarritoDetalle;
import com.mycompany.motogo.domain.TiendaProducto;
import com.mycompany.motogo.repository.CarritoDetalleRepository;
import com.mycompany.motogo.service.dto.CarritoDetalleDTO;
import com.mycompany.motogo.service.mapper.CarritoDetalleMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
import java.time.LocalDate;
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
 * Integration tests for the {@link CarritoDetalleResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class CarritoDetalleResourceIT {

    private static final Integer DEFAULT_CANTIDAD = 1;
    private static final Integer UPDATED_CANTIDAD = 2;

    private static final BigDecimal DEFAULT_PRECIO_UNITARIO = new BigDecimal(1);
    private static final BigDecimal UPDATED_PRECIO_UNITARIO = new BigDecimal(2);

    private static final BigDecimal DEFAULT_SUBTOTAL = new BigDecimal(1);
    private static final BigDecimal UPDATED_SUBTOTAL = new BigDecimal(2);

    private static final LocalDate DEFAULT_FECHA_AGREGADO = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_FECHA_AGREGADO = LocalDate.parse("2023-12-06");

    private static final String ENTITY_API_URL = "/api/carrito-detalles";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private CarritoDetalleRepository carritoDetalleRepository;

    @Autowired
    private CarritoDetalleMapper carritoDetalleMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restCarritoDetalleMockMvc;

    private CarritoDetalle carritoDetalle;

    private CarritoDetalle insertedCarritoDetalle;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static CarritoDetalle createEntity(EntityManager em) {
        CarritoDetalle carritoDetalle = new CarritoDetalle()
            .cantidad(DEFAULT_CANTIDAD)
            .precioUnitario(DEFAULT_PRECIO_UNITARIO)
            .subtotal(DEFAULT_SUBTOTAL)
            .fechaAgregado(DEFAULT_FECHA_AGREGADO);
        // Add required entity
        TiendaProducto tiendaProducto;
        if (TestUtil.findAll(em, TiendaProducto.class).isEmpty()) {
            tiendaProducto = TiendaProductoResourceIT.createEntity(em);
            em.persist(tiendaProducto);
            em.flush();
        } else {
            tiendaProducto = TestUtil.findAll(em, TiendaProducto.class).getFirst();
        }
        carritoDetalle.setTiendaProducto(tiendaProducto);
        // Add required entity
        Carrito carrito;
        if (TestUtil.findAll(em, Carrito.class).isEmpty()) {
            carrito = CarritoResourceIT.createEntity(em);
            em.persist(carrito);
            em.flush();
        } else {
            carrito = TestUtil.findAll(em, Carrito.class).getFirst();
        }
        carritoDetalle.setCarrito(carrito);
        return carritoDetalle;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static CarritoDetalle createUpdatedEntity(EntityManager em) {
        CarritoDetalle updatedCarritoDetalle = new CarritoDetalle()
            .cantidad(UPDATED_CANTIDAD)
            .precioUnitario(UPDATED_PRECIO_UNITARIO)
            .subtotal(UPDATED_SUBTOTAL)
            .fechaAgregado(UPDATED_FECHA_AGREGADO);
        // Add required entity
        TiendaProducto tiendaProducto;
        if (TestUtil.findAll(em, TiendaProducto.class).isEmpty()) {
            tiendaProducto = TiendaProductoResourceIT.createUpdatedEntity(em);
            em.persist(tiendaProducto);
            em.flush();
        } else {
            tiendaProducto = TestUtil.findAll(em, TiendaProducto.class).getFirst();
        }
        updatedCarritoDetalle.setTiendaProducto(tiendaProducto);
        // Add required entity
        Carrito carrito;
        if (TestUtil.findAll(em, Carrito.class).isEmpty()) {
            carrito = CarritoResourceIT.createUpdatedEntity(em);
            em.persist(carrito);
            em.flush();
        } else {
            carrito = TestUtil.findAll(em, Carrito.class).getFirst();
        }
        updatedCarritoDetalle.setCarrito(carrito);
        return updatedCarritoDetalle;
    }

    @BeforeEach
    void initTest() {
        carritoDetalle = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedCarritoDetalle != null) {
            carritoDetalleRepository.delete(insertedCarritoDetalle);
            insertedCarritoDetalle = null;
        }
    }

    @Test
    @Transactional
    void createCarritoDetalle() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the CarritoDetalle
        CarritoDetalleDTO carritoDetalleDTO = carritoDetalleMapper.toDto(carritoDetalle);
        var returnedCarritoDetalleDTO = om.readValue(
            restCarritoDetalleMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(carritoDetalleDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            CarritoDetalleDTO.class
        );

        // Validate the CarritoDetalle in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedCarritoDetalle = carritoDetalleMapper.toEntity(returnedCarritoDetalleDTO);
        assertCarritoDetalleUpdatableFieldsEquals(returnedCarritoDetalle, getPersistedCarritoDetalle(returnedCarritoDetalle));

        insertedCarritoDetalle = returnedCarritoDetalle;
    }

    @Test
    @Transactional
    void createCarritoDetalleWithExistingId() throws Exception {
        // Create the CarritoDetalle with an existing ID
        carritoDetalle.setId(1L);
        CarritoDetalleDTO carritoDetalleDTO = carritoDetalleMapper.toDto(carritoDetalle);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restCarritoDetalleMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(carritoDetalleDTO)))
            .andExpect(status().isBadRequest());

        // Validate the CarritoDetalle in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkCantidadIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        carritoDetalle.setCantidad(null);

        // Create the CarritoDetalle, which fails.
        CarritoDetalleDTO carritoDetalleDTO = carritoDetalleMapper.toDto(carritoDetalle);

        restCarritoDetalleMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(carritoDetalleDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPrecioUnitarioIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        carritoDetalle.setPrecioUnitario(null);

        // Create the CarritoDetalle, which fails.
        CarritoDetalleDTO carritoDetalleDTO = carritoDetalleMapper.toDto(carritoDetalle);

        restCarritoDetalleMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(carritoDetalleDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkSubtotalIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        carritoDetalle.setSubtotal(null);

        // Create the CarritoDetalle, which fails.
        CarritoDetalleDTO carritoDetalleDTO = carritoDetalleMapper.toDto(carritoDetalle);

        restCarritoDetalleMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(carritoDetalleDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllCarritoDetalles() throws Exception {
        // Initialize the database
        insertedCarritoDetalle = carritoDetalleRepository.saveAndFlush(carritoDetalle);

        // Get all the carritoDetalleList
        restCarritoDetalleMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(carritoDetalle.getId().intValue())))
            .andExpect(jsonPath("$.[*].cantidad").value(hasItem(DEFAULT_CANTIDAD)))
            .andExpect(jsonPath("$.[*].precioUnitario").value(hasItem(sameNumber(DEFAULT_PRECIO_UNITARIO))))
            .andExpect(jsonPath("$.[*].subtotal").value(hasItem(sameNumber(DEFAULT_SUBTOTAL))))
            .andExpect(jsonPath("$.[*].fechaAgregado").value(hasItem(DEFAULT_FECHA_AGREGADO.toString())));
    }

    @Test
    @Transactional
    void getCarritoDetalle() throws Exception {
        // Initialize the database
        insertedCarritoDetalle = carritoDetalleRepository.saveAndFlush(carritoDetalle);

        // Get the carritoDetalle
        restCarritoDetalleMockMvc
            .perform(get(ENTITY_API_URL_ID, carritoDetalle.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(carritoDetalle.getId().intValue()))
            .andExpect(jsonPath("$.cantidad").value(DEFAULT_CANTIDAD))
            .andExpect(jsonPath("$.precioUnitario").value(sameNumber(DEFAULT_PRECIO_UNITARIO)))
            .andExpect(jsonPath("$.subtotal").value(sameNumber(DEFAULT_SUBTOTAL)))
            .andExpect(jsonPath("$.fechaAgregado").value(DEFAULT_FECHA_AGREGADO.toString()));
    }

    @Test
    @Transactional
    void getNonExistingCarritoDetalle() throws Exception {
        // Get the carritoDetalle
        restCarritoDetalleMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingCarritoDetalle() throws Exception {
        // Initialize the database
        insertedCarritoDetalle = carritoDetalleRepository.saveAndFlush(carritoDetalle);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the carritoDetalle
        CarritoDetalle updatedCarritoDetalle = carritoDetalleRepository.findById(carritoDetalle.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedCarritoDetalle are not directly saved in db
        em.detach(updatedCarritoDetalle);
        updatedCarritoDetalle
            .cantidad(UPDATED_CANTIDAD)
            .precioUnitario(UPDATED_PRECIO_UNITARIO)
            .subtotal(UPDATED_SUBTOTAL)
            .fechaAgregado(UPDATED_FECHA_AGREGADO);
        CarritoDetalleDTO carritoDetalleDTO = carritoDetalleMapper.toDto(updatedCarritoDetalle);

        restCarritoDetalleMockMvc
            .perform(
                put(ENTITY_API_URL_ID, carritoDetalleDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(carritoDetalleDTO))
            )
            .andExpect(status().isOk());

        // Validate the CarritoDetalle in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedCarritoDetalleToMatchAllProperties(updatedCarritoDetalle);
    }

    @Test
    @Transactional
    void putNonExistingCarritoDetalle() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        carritoDetalle.setId(longCount.incrementAndGet());

        // Create the CarritoDetalle
        CarritoDetalleDTO carritoDetalleDTO = carritoDetalleMapper.toDto(carritoDetalle);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCarritoDetalleMockMvc
            .perform(
                put(ENTITY_API_URL_ID, carritoDetalleDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(carritoDetalleDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CarritoDetalle in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchCarritoDetalle() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        carritoDetalle.setId(longCount.incrementAndGet());

        // Create the CarritoDetalle
        CarritoDetalleDTO carritoDetalleDTO = carritoDetalleMapper.toDto(carritoDetalle);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCarritoDetalleMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(carritoDetalleDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CarritoDetalle in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamCarritoDetalle() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        carritoDetalle.setId(longCount.incrementAndGet());

        // Create the CarritoDetalle
        CarritoDetalleDTO carritoDetalleDTO = carritoDetalleMapper.toDto(carritoDetalle);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCarritoDetalleMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(carritoDetalleDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the CarritoDetalle in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateCarritoDetalleWithPatch() throws Exception {
        // Initialize the database
        insertedCarritoDetalle = carritoDetalleRepository.saveAndFlush(carritoDetalle);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the carritoDetalle using partial update
        CarritoDetalle partialUpdatedCarritoDetalle = new CarritoDetalle();
        partialUpdatedCarritoDetalle.setId(carritoDetalle.getId());

        partialUpdatedCarritoDetalle
            .cantidad(UPDATED_CANTIDAD)
            .precioUnitario(UPDATED_PRECIO_UNITARIO)
            .subtotal(UPDATED_SUBTOTAL)
            .fechaAgregado(UPDATED_FECHA_AGREGADO);

        restCarritoDetalleMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCarritoDetalle.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCarritoDetalle))
            )
            .andExpect(status().isOk());

        // Validate the CarritoDetalle in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCarritoDetalleUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedCarritoDetalle, carritoDetalle),
            getPersistedCarritoDetalle(carritoDetalle)
        );
    }

    @Test
    @Transactional
    void fullUpdateCarritoDetalleWithPatch() throws Exception {
        // Initialize the database
        insertedCarritoDetalle = carritoDetalleRepository.saveAndFlush(carritoDetalle);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the carritoDetalle using partial update
        CarritoDetalle partialUpdatedCarritoDetalle = new CarritoDetalle();
        partialUpdatedCarritoDetalle.setId(carritoDetalle.getId());

        partialUpdatedCarritoDetalle
            .cantidad(UPDATED_CANTIDAD)
            .precioUnitario(UPDATED_PRECIO_UNITARIO)
            .subtotal(UPDATED_SUBTOTAL)
            .fechaAgregado(UPDATED_FECHA_AGREGADO);

        restCarritoDetalleMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCarritoDetalle.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCarritoDetalle))
            )
            .andExpect(status().isOk());

        // Validate the CarritoDetalle in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCarritoDetalleUpdatableFieldsEquals(partialUpdatedCarritoDetalle, getPersistedCarritoDetalle(partialUpdatedCarritoDetalle));
    }

    @Test
    @Transactional
    void patchNonExistingCarritoDetalle() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        carritoDetalle.setId(longCount.incrementAndGet());

        // Create the CarritoDetalle
        CarritoDetalleDTO carritoDetalleDTO = carritoDetalleMapper.toDto(carritoDetalle);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCarritoDetalleMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, carritoDetalleDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(carritoDetalleDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CarritoDetalle in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchCarritoDetalle() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        carritoDetalle.setId(longCount.incrementAndGet());

        // Create the CarritoDetalle
        CarritoDetalleDTO carritoDetalleDTO = carritoDetalleMapper.toDto(carritoDetalle);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCarritoDetalleMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(carritoDetalleDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CarritoDetalle in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamCarritoDetalle() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        carritoDetalle.setId(longCount.incrementAndGet());

        // Create the CarritoDetalle
        CarritoDetalleDTO carritoDetalleDTO = carritoDetalleMapper.toDto(carritoDetalle);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCarritoDetalleMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(carritoDetalleDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the CarritoDetalle in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteCarritoDetalle() throws Exception {
        // Initialize the database
        insertedCarritoDetalle = carritoDetalleRepository.saveAndFlush(carritoDetalle);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the carritoDetalle
        restCarritoDetalleMockMvc
            .perform(delete(ENTITY_API_URL_ID, carritoDetalle.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return carritoDetalleRepository.count();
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

    protected CarritoDetalle getPersistedCarritoDetalle(CarritoDetalle carritoDetalle) {
        return carritoDetalleRepository.findById(carritoDetalle.getId()).orElseThrow();
    }

    protected void assertPersistedCarritoDetalleToMatchAllProperties(CarritoDetalle expectedCarritoDetalle) {
        assertCarritoDetalleAllPropertiesEquals(expectedCarritoDetalle, getPersistedCarritoDetalle(expectedCarritoDetalle));
    }

    protected void assertPersistedCarritoDetalleToMatchUpdatableProperties(CarritoDetalle expectedCarritoDetalle) {
        assertCarritoDetalleAllUpdatablePropertiesEquals(expectedCarritoDetalle, getPersistedCarritoDetalle(expectedCarritoDetalle));
    }
}
