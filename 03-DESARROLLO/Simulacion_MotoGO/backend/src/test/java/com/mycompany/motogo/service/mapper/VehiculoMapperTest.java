package com.mycompany.motogo.service.mapper;

import static com.mycompany.motogo.domain.VehiculoAsserts.*;
import static com.mycompany.motogo.domain.VehiculoTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class VehiculoMapperTest {

    private VehiculoMapper vehiculoMapper;

    @BeforeEach
    void setUp() {
        vehiculoMapper = new VehiculoMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getVehiculoSample1();
        var actual = vehiculoMapper.toEntity(vehiculoMapper.toDto(expected));
        assertVehiculoAllPropertiesEquals(expected, actual);
    }
}
