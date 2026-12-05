package com.mycompany.motogo.service.mapper;

import static com.mycompany.motogo.domain.CompatibilidadProductoAsserts.*;
import static com.mycompany.motogo.domain.CompatibilidadProductoTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CompatibilidadProductoMapperTest {

    private CompatibilidadProductoMapper compatibilidadProductoMapper;

    @BeforeEach
    void setUp() {
        compatibilidadProductoMapper = new CompatibilidadProductoMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getCompatibilidadProductoSample1();
        var actual = compatibilidadProductoMapper.toEntity(compatibilidadProductoMapper.toDto(expected));
        assertCompatibilidadProductoAllPropertiesEquals(expected, actual);
    }
}
