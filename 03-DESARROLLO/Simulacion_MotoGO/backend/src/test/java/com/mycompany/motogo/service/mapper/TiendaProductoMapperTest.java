package com.mycompany.motogo.service.mapper;

import static com.mycompany.motogo.domain.TiendaProductoAsserts.*;
import static com.mycompany.motogo.domain.TiendaProductoTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TiendaProductoMapperTest {

    private TiendaProductoMapper tiendaProductoMapper;

    @BeforeEach
    void setUp() {
        tiendaProductoMapper = new TiendaProductoMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getTiendaProductoSample1();
        var actual = tiendaProductoMapper.toEntity(tiendaProductoMapper.toDto(expected));
        assertTiendaProductoAllPropertiesEquals(expected, actual);
    }
}
