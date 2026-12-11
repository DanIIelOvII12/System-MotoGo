package com.mycompany.motogo.service.mapper;

import static com.mycompany.motogo.domain.MarcaMotoAsserts.*;
import static com.mycompany.motogo.domain.MarcaMotoTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MarcaMotoMapperTest {

    private MarcaMotoMapper marcaMotoMapper;

    @BeforeEach
    void setUp() {
        marcaMotoMapper = new MarcaMotoMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getMarcaMotoSample1();
        var actual = marcaMotoMapper.toEntity(marcaMotoMapper.toDto(expected));
        assertMarcaMotoAllPropertiesEquals(expected, actual);
    }
}
