package com.mycompany.motogo.service.mapper;

import static com.mycompany.motogo.domain.TipoVehiculoAsserts.*;
import static com.mycompany.motogo.domain.TipoVehiculoTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TipoVehiculoMapperTest {

    private TipoVehiculoMapper tipoVehiculoMapper;

    @BeforeEach
    void setUp() {
        tipoVehiculoMapper = new TipoVehiculoMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getTipoVehiculoSample1();
        var actual = tipoVehiculoMapper.toEntity(tipoVehiculoMapper.toDto(expected));
        assertTipoVehiculoAllPropertiesEquals(expected, actual);
    }
}
