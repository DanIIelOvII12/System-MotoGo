package com.mycompany.motogo.service.mapper;

import static com.mycompany.motogo.domain.TiendaCategoriaAsserts.*;
import static com.mycompany.motogo.domain.TiendaCategoriaTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TiendaCategoriaMapperTest {

    private TiendaCategoriaMapper tiendaCategoriaMapper;

    @BeforeEach
    void setUp() {
        tiendaCategoriaMapper = new TiendaCategoriaMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getTiendaCategoriaSample1();
        var actual = tiendaCategoriaMapper.toEntity(tiendaCategoriaMapper.toDto(expected));
        assertTiendaCategoriaAllPropertiesEquals(expected, actual);
    }
}
