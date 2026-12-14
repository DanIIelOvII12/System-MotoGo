package com.mycompany.motogo.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.motogo.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class CompatibilidadProductoDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(CompatibilidadProductoDTO.class);
        CompatibilidadProductoDTO compatibilidadProductoDTO1 = new CompatibilidadProductoDTO();
        compatibilidadProductoDTO1.setId(1L);
        CompatibilidadProductoDTO compatibilidadProductoDTO2 = new CompatibilidadProductoDTO();
        assertThat(compatibilidadProductoDTO1).isNotEqualTo(compatibilidadProductoDTO2);
        compatibilidadProductoDTO2.setId(compatibilidadProductoDTO1.getId());
        assertThat(compatibilidadProductoDTO1).isEqualTo(compatibilidadProductoDTO2);
        compatibilidadProductoDTO2.setId(2L);
        assertThat(compatibilidadProductoDTO1).isNotEqualTo(compatibilidadProductoDTO2);
        compatibilidadProductoDTO1.setId(null);
        assertThat(compatibilidadProductoDTO1).isNotEqualTo(compatibilidadProductoDTO2);
    }
}
