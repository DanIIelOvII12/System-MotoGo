package com.mycompany.motogo.web.rest;

import static com.mycompany.motogo.domain.TiendaProductoAsserts.*;
import static com.mycompany.motogo.web.rest.TestUtil.createUpdateProxyForBean;
import static com.mycompany.motogo.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.mycompany.motogo.IntegrationTest;
import com.mycompany.motogo.domain.Producto;
import com.mycompany.motogo.domain.Tienda;
import com.mycompany.motogo.domain.TiendaProducto;
import com.mycompany.motogo.domain.enumeration.Estado;
import com.mycompany.motogo.repository.TiendaProductoRepository;
import com.mycompany.motogo.service.TiendaProductoService;
import com.mycompany.motogo.service.dto.TiendaProductoDTO;
import com.mycompany.motogo.service.mapper.TiendaProductoMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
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
 * Integration tests for the {@link TiendaProductoResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class TiendaProductoResourceIT {

    private static final BigDecimal DEFAULT_PRECIO = new BigDecimal(1);
    private static final BigDecimal UPDATED_PRECIO = new BigDecimal(2);

    private static final Integer DEFAULT_STOCK = 1;
    private static final Integer UPDATED_STOCK = 2;

    private static final Integer DEFAULT_GARANTIA_DIAS = 1;
    private static final Integer UPDATED_GARANTIA_DIAS = 2;

    private static final Estado DEFAULT_ESTADO = Estado.ACTIVO;
    private static final Estado UPDATED_ESTADO = Estado.INACTIVO;

    private static final LocalDate DEFAULT_FECHA_PUBLICACION = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_FECHA_PUBLICACION = LocalDate.parse("2023-12-06");

    private static final LocalDate DEFAULT_FECHA_ACTUALIZACION = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_FECHA_ACTUALIZACION = LocalDate.parse("2023-12-06");

    private static final String ENTITY_API_URL = "/api/tienda-productos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TiendaProductoRepository tiendaProductoRepository;

    @Mock
    private TiendaProductoRepository tiendaProductoRepositoryMock;

    @Autowired
    private TiendaProductoMapper tiendaProductoMapper;

    @Mock
    private TiendaProductoService tiendaProductoServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTiendaProductoMockMvc;

    private TiendaProducto tiendaProducto;

    private TiendaProducto insertedTiendaProducto;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TiendaProducto createEntity(EntityManager em) {
        TiendaProducto tiendaProducto = new TiendaProducto()
            .precio(DEFAULT_PRECIO)
            .stock(DEFAULT_STOCK)
            .garantiaDias(DEFAULT_GARANTIA_DIAS)
            .estado(DEFAULT_ESTADO)
            .fechaPublicacion(DEFAULT_FECHA_PUBLICACION)
            .fechaActualizacion(DEFAULT_FECHA_ACTUALIZACION);
        // Add required entity
        Tienda tienda;
        if (TestUtil.findAll(em, Tienda.class).isEmpty()) {
            tienda = TiendaResourceIT.createEntity(em);
            em.persist(tienda);
            em.flush();
        } else {
            tienda = TestUtil.findAll(em, Tienda.class).getFirst();
        }
        tiendaProducto.setTienda(tienda);
        // Add required entity
        Producto producto;
        if (TestUtil.findAll(em, Producto.class).isEmpty()) {
            producto = ProductoResourceIT.createEntity(em);
            em.persist(producto);
            em.flush();
        } else {
            producto = TestUtil.findAll(em, Producto.class).getFirst();
        }
        tiendaProducto.setProducto(producto);
        return tiendaProducto;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TiendaProducto createUpdatedEntity(EntityManager em) {
        TiendaProducto updatedTiendaProducto = new TiendaProducto()
            .precio(UPDATED_PRECIO)
            .stock(UPDATED_STOCK)
            .garantiaDias(UPDATED_GARANTIA_DIAS)
            .estado(UPDATED_ESTADO)
            .fechaPublicacion(UPDATED_FECHA_PUBLICACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION);
        // Add required entity
        Tienda tienda;
        if (TestUtil.findAll(em, Tienda.class).isEmpty()) {
            tienda = TiendaResourceIT.createUpdatedEntity(em);
            em.persist(tienda);
            em.flush();
        } else {
            tienda = TestUtil.findAll(em, Tienda.class).getFirst();
        }
        updatedTiendaProducto.setTienda(tienda);
        // Add required entity
        Producto producto;
        if (TestUtil.findAll(em, Producto.class).isEmpty()) {
            producto = ProductoResourceIT.createUpdatedEntity(em);
            em.persist(producto);
            em.flush();
        } else {
            producto = TestUtil.findAll(em, Producto.class).getFirst();
        }
        updatedTiendaProducto.setProducto(producto);
        return updatedTiendaProducto;
    }

    @BeforeEach
    void initTest() {
        tiendaProducto = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedTiendaProducto != null) {
            tiendaProductoRepository.delete(insertedTiendaProducto);
            insertedTiendaProducto = null;
        }
    }

    @Test
    @Transactional
    void createTiendaProducto() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the TiendaProducto
        TiendaProductoDTO tiendaProductoDTO = tiendaProductoMapper.toDto(tiendaProducto);
        var returnedTiendaProductoDTO = om.readValue(
            restTiendaProductoMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tiendaProductoDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TiendaProductoDTO.class
        );

        // Validate the TiendaProducto in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedTiendaProducto = tiendaProductoMapper.toEntity(returnedTiendaProductoDTO);
        assertTiendaProductoUpdatableFieldsEquals(returnedTiendaProducto, getPersistedTiendaProducto(returnedTiendaProducto));

        insertedTiendaProducto = returnedTiendaProducto;
    }

    @Test
    @Transactional
    void createTiendaProductoWithExistingId() throws Exception {
        // Create the TiendaProducto with an existing ID
        tiendaProducto.setId(1L);
        TiendaProductoDTO tiendaProductoDTO = tiendaProductoMapper.toDto(tiendaProducto);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTiendaProductoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tiendaProductoDTO)))
            .andExpect(status().isBadRequest());

        // Validate the TiendaProducto in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkPrecioIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tiendaProducto.setPrecio(null);

        // Create the TiendaProducto, which fails.
        TiendaProductoDTO tiendaProductoDTO = tiendaProductoMapper.toDto(tiendaProducto);

        restTiendaProductoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tiendaProductoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStockIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tiendaProducto.setStock(null);

        // Create the TiendaProducto, which fails.
        TiendaProductoDTO tiendaProductoDTO = tiendaProductoMapper.toDto(tiendaProducto);

        restTiendaProductoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tiendaProductoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEstadoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tiendaProducto.setEstado(null);

        // Create the TiendaProducto, which fails.
        TiendaProductoDTO tiendaProductoDTO = tiendaProductoMapper.toDto(tiendaProducto);

        restTiendaProductoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tiendaProductoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllTiendaProductos() throws Exception {
        // Initialize the database
        insertedTiendaProducto = tiendaProductoRepository.saveAndFlush(tiendaProducto);

        // Get all the tiendaProductoList
        restTiendaProductoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(tiendaProducto.getId().intValue())))
            .andExpect(jsonPath("$.[*].precio").value(hasItem(sameNumber(DEFAULT_PRECIO))))
            .andExpect(jsonPath("$.[*].stock").value(hasItem(DEFAULT_STOCK)))
            .andExpect(jsonPath("$.[*].garantiaDias").value(hasItem(DEFAULT_GARANTIA_DIAS)))
            .andExpect(jsonPath("$.[*].estado").value(hasItem(DEFAULT_ESTADO.toString())))
            .andExpect(jsonPath("$.[*].fechaPublicacion").value(hasItem(DEFAULT_FECHA_PUBLICACION.toString())))
            .andExpect(jsonPath("$.[*].fechaActualizacion").value(hasItem(DEFAULT_FECHA_ACTUALIZACION.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTiendaProductosWithEagerRelationshipsIsEnabled() throws Exception {
        when(tiendaProductoServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restTiendaProductoMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(tiendaProductoServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTiendaProductosWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(tiendaProductoServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restTiendaProductoMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(tiendaProductoRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getTiendaProducto() throws Exception {
        // Initialize the database
        insertedTiendaProducto = tiendaProductoRepository.saveAndFlush(tiendaProducto);

        // Get the tiendaProducto
        restTiendaProductoMockMvc
            .perform(get(ENTITY_API_URL_ID, tiendaProducto.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(tiendaProducto.getId().intValue()))
            .andExpect(jsonPath("$.precio").value(sameNumber(DEFAULT_PRECIO)))
            .andExpect(jsonPath("$.stock").value(DEFAULT_STOCK))
            .andExpect(jsonPath("$.garantiaDias").value(DEFAULT_GARANTIA_DIAS))
            .andExpect(jsonPath("$.estado").value(DEFAULT_ESTADO.toString()))
            .andExpect(jsonPath("$.fechaPublicacion").value(DEFAULT_FECHA_PUBLICACION.toString()))
            .andExpect(jsonPath("$.fechaActualizacion").value(DEFAULT_FECHA_ACTUALIZACION.toString()));
    }

    @Test
    @Transactional
    void getNonExistingTiendaProducto() throws Exception {
        // Get the tiendaProducto
        restTiendaProductoMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTiendaProducto() throws Exception {
        // Initialize the database
        insertedTiendaProducto = tiendaProductoRepository.saveAndFlush(tiendaProducto);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tiendaProducto
        TiendaProducto updatedTiendaProducto = tiendaProductoRepository.findById(tiendaProducto.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTiendaProducto are not directly saved in db
        em.detach(updatedTiendaProducto);
        updatedTiendaProducto
            .precio(UPDATED_PRECIO)
            .stock(UPDATED_STOCK)
            .garantiaDias(UPDATED_GARANTIA_DIAS)
            .estado(UPDATED_ESTADO)
            .fechaPublicacion(UPDATED_FECHA_PUBLICACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION);
        TiendaProductoDTO tiendaProductoDTO = tiendaProductoMapper.toDto(updatedTiendaProducto);

        restTiendaProductoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, tiendaProductoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tiendaProductoDTO))
            )
            .andExpect(status().isOk());

        // Validate the TiendaProducto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTiendaProductoToMatchAllProperties(updatedTiendaProducto);
    }

    @Test
    @Transactional
    void putNonExistingTiendaProducto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tiendaProducto.setId(longCount.incrementAndGet());

        // Create the TiendaProducto
        TiendaProductoDTO tiendaProductoDTO = tiendaProductoMapper.toDto(tiendaProducto);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTiendaProductoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, tiendaProductoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tiendaProductoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TiendaProducto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTiendaProducto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tiendaProducto.setId(longCount.incrementAndGet());

        // Create the TiendaProducto
        TiendaProductoDTO tiendaProductoDTO = tiendaProductoMapper.toDto(tiendaProducto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTiendaProductoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tiendaProductoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TiendaProducto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTiendaProducto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tiendaProducto.setId(longCount.incrementAndGet());

        // Create the TiendaProducto
        TiendaProductoDTO tiendaProductoDTO = tiendaProductoMapper.toDto(tiendaProducto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTiendaProductoMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tiendaProductoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TiendaProducto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTiendaProductoWithPatch() throws Exception {
        // Initialize the database
        insertedTiendaProducto = tiendaProductoRepository.saveAndFlush(tiendaProducto);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tiendaProducto using partial update
        TiendaProducto partialUpdatedTiendaProducto = new TiendaProducto();
        partialUpdatedTiendaProducto.setId(tiendaProducto.getId());

        partialUpdatedTiendaProducto.precio(UPDATED_PRECIO).stock(UPDATED_STOCK).garantiaDias(UPDATED_GARANTIA_DIAS).estado(UPDATED_ESTADO);

        restTiendaProductoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTiendaProducto.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTiendaProducto))
            )
            .andExpect(status().isOk());

        // Validate the TiendaProducto in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTiendaProductoUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedTiendaProducto, tiendaProducto),
            getPersistedTiendaProducto(tiendaProducto)
        );
    }

    @Test
    @Transactional
    void fullUpdateTiendaProductoWithPatch() throws Exception {
        // Initialize the database
        insertedTiendaProducto = tiendaProductoRepository.saveAndFlush(tiendaProducto);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tiendaProducto using partial update
        TiendaProducto partialUpdatedTiendaProducto = new TiendaProducto();
        partialUpdatedTiendaProducto.setId(tiendaProducto.getId());

        partialUpdatedTiendaProducto
            .precio(UPDATED_PRECIO)
            .stock(UPDATED_STOCK)
            .garantiaDias(UPDATED_GARANTIA_DIAS)
            .estado(UPDATED_ESTADO)
            .fechaPublicacion(UPDATED_FECHA_PUBLICACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION);

        restTiendaProductoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTiendaProducto.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTiendaProducto))
            )
            .andExpect(status().isOk());

        // Validate the TiendaProducto in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTiendaProductoUpdatableFieldsEquals(partialUpdatedTiendaProducto, getPersistedTiendaProducto(partialUpdatedTiendaProducto));
    }

    @Test
    @Transactional
    void patchNonExistingTiendaProducto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tiendaProducto.setId(longCount.incrementAndGet());

        // Create the TiendaProducto
        TiendaProductoDTO tiendaProductoDTO = tiendaProductoMapper.toDto(tiendaProducto);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTiendaProductoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, tiendaProductoDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(tiendaProductoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TiendaProducto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTiendaProducto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tiendaProducto.setId(longCount.incrementAndGet());

        // Create the TiendaProducto
        TiendaProductoDTO tiendaProductoDTO = tiendaProductoMapper.toDto(tiendaProducto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTiendaProductoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(tiendaProductoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TiendaProducto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTiendaProducto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tiendaProducto.setId(longCount.incrementAndGet());

        // Create the TiendaProducto
        TiendaProductoDTO tiendaProductoDTO = tiendaProductoMapper.toDto(tiendaProducto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTiendaProductoMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(tiendaProductoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TiendaProducto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTiendaProducto() throws Exception {
        // Initialize the database
        insertedTiendaProducto = tiendaProductoRepository.saveAndFlush(tiendaProducto);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the tiendaProducto
        restTiendaProductoMockMvc
            .perform(delete(ENTITY_API_URL_ID, tiendaProducto.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return tiendaProductoRepository.count();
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

    protected TiendaProducto getPersistedTiendaProducto(TiendaProducto tiendaProducto) {
        return tiendaProductoRepository.findById(tiendaProducto.getId()).orElseThrow();
    }

    protected void assertPersistedTiendaProductoToMatchAllProperties(TiendaProducto expectedTiendaProducto) {
        assertTiendaProductoAllPropertiesEquals(expectedTiendaProducto, getPersistedTiendaProducto(expectedTiendaProducto));
    }

    protected void assertPersistedTiendaProductoToMatchUpdatableProperties(TiendaProducto expectedTiendaProducto) {
        assertTiendaProductoAllUpdatablePropertiesEquals(expectedTiendaProducto, getPersistedTiendaProducto(expectedTiendaProducto));
    }
}
