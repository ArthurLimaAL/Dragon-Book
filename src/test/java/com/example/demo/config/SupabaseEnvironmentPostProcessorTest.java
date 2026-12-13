package com.example.demo.config;

import org.junit.jupiter.api.Test;
import org.springframework.mock.env.MockEnvironment;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SupabaseEnvironmentPostProcessorTest {

    private final SupabaseEnvironmentPostProcessor conferente = new SupabaseEnvironmentPostProcessor();

    @Test
    void semVariavelDoSupabaseExplicaOQueCorrigir() {
        MockEnvironment ambiente = new MockEnvironment()
                .withProperty("spring.datasource.url", "${SUPABASE_DB_URL}");

        IllegalStateException erro = assertThrows(IllegalStateException.class,
                () -> conferente.postProcessEnvironment(ambiente, null));

        assertTrue(erro.getMessage().contains("SUPABASE_DB_URL"));
        assertTrue(erro.getMessage().contains(".env"));
    }

    @Test
    void comValoresDeExemploExplicaOQueCorrigir() {
        MockEnvironment ambiente = new MockEnvironment()
                .withProperty("spring.datasource.url", "${SUPABASE_DB_URL}")
                .withProperty("SUPABASE_DB_URL",
                        "jdbc:postgresql://aws-0-SUA-REGIAO.pooler.supabase.com:5432/postgres"
                                + "?user=postgres.exemplo&password=SUA-SENHA-DO-BANCO&sslmode=require");

        assertThrows(IllegalStateException.class,
                () -> conferente.postProcessEnvironment(ambiente, null));
    }

    @Test
    void comUrlValidaNaoReclama() {
        MockEnvironment ambiente = new MockEnvironment()
                .withProperty("spring.datasource.url", "${SUPABASE_DB_URL}")
                .withProperty("SUPABASE_DB_URL",
                        "jdbc:postgresql://aws-1-sa-east-1.pooler.supabase.com:5432/postgres"
                                + "?user=postgres.exemplo&password=segredo&sslmode=require");

        assertDoesNotThrow(() -> conferente.postProcessEnvironment(ambiente, null));
    }

    @Test
    void comBancoLocalNaoExigeSupabase() {
        MockEnvironment ambiente = new MockEnvironment()
                .withProperty("spring.datasource.url", "jdbc:h2:mem:dragons");

        assertDoesNotThrow(() -> conferente.postProcessEnvironment(ambiente, null));
    }
}
