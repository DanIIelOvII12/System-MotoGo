package com.mycompany.motogo.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.motogo.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MarcaMotoDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(MarcaMotoDTO.class);
        MarcaMotoDTO marcaMotoDTO1 = new MarcaMotoDTO();
        marcaMotoDTO1.setId(1L);
        MarcaMotoDTO marcaMotoDTO2 = new MarcaMotoDTO();
        assertThat(marcaMotoDTO1).isNotEqualTo(marcaMotoDTO2);
        marcaMotoDTO2.setId(marcaMotoDTO1.getId());
        assertThat(marcaMotoDTO1).isEqualTo(marcaMotoDTO2);
        marcaMotoDTO2.setId(2L);
        assertThat(marcaMotoDTO1).isNotEqualTo(marcaMotoDTO2);
        marcaMotoDTO1.setId(null);
        assertThat(marcaMotoDTO1).isNotEqualTo(marcaMotoDTO2);
    }
}
