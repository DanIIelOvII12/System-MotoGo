package com.mycompany.motogo.domain;

import static com.mycompany.motogo.domain.ClienteTestSamples.*;
import static com.mycompany.motogo.domain.TipoDocumentoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.motogo.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class TipoDocumentoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TipoDocumento.class);
        TipoDocumento tipoDocumento1 = getTipoDocumentoSample1();
        TipoDocumento tipoDocumento2 = new TipoDocumento();
        assertThat(tipoDocumento1).isNotEqualTo(tipoDocumento2);

        tipoDocumento2.setId(tipoDocumento1.getId());
        assertThat(tipoDocumento1).isEqualTo(tipoDocumento2);

        tipoDocumento2 = getTipoDocumentoSample2();
        assertThat(tipoDocumento1).isNotEqualTo(tipoDocumento2);
    }

    @Test
    void clientesTest() {
        TipoDocumento tipoDocumento = getTipoDocumentoRandomSampleGenerator();
        Cliente clienteBack = getClienteRandomSampleGenerator();

        tipoDocumento.addClientes(clienteBack);
        assertThat(tipoDocumento.getClienteses()).containsOnly(clienteBack);
        assertThat(clienteBack.getTipoDocumento()).isEqualTo(tipoDocumento);

        tipoDocumento.removeClientes(clienteBack);
        assertThat(tipoDocumento.getClienteses()).doesNotContain(clienteBack);
        assertThat(clienteBack.getTipoDocumento()).isNull();

        tipoDocumento.clienteses(new HashSet<>(Set.of(clienteBack)));
        assertThat(tipoDocumento.getClienteses()).containsOnly(clienteBack);
        assertThat(clienteBack.getTipoDocumento()).isEqualTo(tipoDocumento);

        tipoDocumento.setClienteses(new HashSet<>());
        assertThat(tipoDocumento.getClienteses()).doesNotContain(clienteBack);
        assertThat(clienteBack.getTipoDocumento()).isNull();
    }
}
