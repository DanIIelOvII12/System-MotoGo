package com.mycompany.motogo.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.motogo.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ModeloMotoDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ModeloMotoDTO.class);
        ModeloMotoDTO modeloMotoDTO1 = new ModeloMotoDTO();
        modeloMotoDTO1.setId(1L);
        ModeloMotoDTO modeloMotoDTO2 = new ModeloMotoDTO();
        assertThat(modeloMotoDTO1).isNotEqualTo(modeloMotoDTO2);
        modeloMotoDTO2.setId(modeloMotoDTO1.getId());
        assertThat(modeloMotoDTO1).isEqualTo(modeloMotoDTO2);
        modeloMotoDTO2.setId(2L);
        assertThat(modeloMotoDTO1).isNotEqualTo(modeloMotoDTO2);
        modeloMotoDTO1.setId(null);
        assertThat(modeloMotoDTO1).isNotEqualTo(modeloMotoDTO2);
    }
}
