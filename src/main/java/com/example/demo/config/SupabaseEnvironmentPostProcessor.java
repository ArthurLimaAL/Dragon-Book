package com.example.demo.config;

import org.springframework.boot.EnvironmentPostProcessor;
import org.springframework.boot.SpringApplication;
import org.springframework.core.Ordered;
import org.springframework.core.env.ConfigurableEnvironment;

/**
 * Confere a configuração do Supabase antes de o Spring tentar abrir a conexão.
 *
 * <p>Sem essa conferência, um {@code .env} faltando ou ainda com os valores de
 * exemplo do {@code .env.example} vira um erro genérico do Maven
 * ("Process terminated with exit code: 1"), que não diz o que está errado.
 * Aqui a aplicação para na hora, com a explicação do que corrigir.</p>
 *
 * <p>Com o perfil {@code local} (banco H2 em memória) a conferência é pulada,
 * porque nesse caso o Supabase não é usado.</p>
 */
public class SupabaseEnvironmentPostProcessor implements EnvironmentPostProcessor, Ordered {

    @Override
    public void postProcessEnvironment(ConfigurableEnvironment environment, SpringApplication application) {
        String datasourceUrl;
        try {
            datasourceUrl = environment.getProperty("spring.datasource.url");
        } catch (IllegalArgumentException placeholderNaoResolvido) {
            // spring.datasource.url=${SUPABASE_DB_URL} e a variável não existe.
            throw erroDeConfiguracao();
        }

        if (datasourceUrl != null && datasourceUrl.startsWith("jdbc:h2:")) {
            return;
        }

        String supabaseUrl = environment.getProperty("SUPABASE_DB_URL");
        String url = (supabaseUrl != null && !supabaseUrl.isBlank()) ? supabaseUrl.trim() : datasourceUrl;

        if (url == null || url.isBlank()
                || url.contains("SUA-")
                || url.contains("COLE-")
                || url.contains("YOUR-PASSWORD")
                || !url.startsWith("jdbc:postgresql://")) {
            throw erroDeConfiguracao();
        }
    }

    @Override
    public int getOrder() {
        // Depois que o application.properties e o .env já foram lidos.
        return Ordered.LOWEST_PRECEDENCE;
    }

    private IllegalStateException erroDeConfiguracao() {
        return new IllegalStateException("""

                =====================================================================
                A API não subiu porque a conexão com o Supabase não está configurada.

                Confira o arquivo .env na raiz do projeto (na pasta demo, ao lado
                do pom.xml). Ele precisa ter uma linha assim, com os valores reais:

                SUPABASE_DB_URL=jdbc:postgresql://<host-do-supabase>:5432/postgres?user=postgres.<projeto>&password=<senha-do-banco>&sslmode=require

                Para pegar a URL pronta: no Supabase, clique em Connect, escolha
                Session pooler (porta 5432) e a aba JDBC. Copie a URL inteira,
                sem trocar pedaços dela, e substitua só a senha.

                Erros comuns:
                - o arquivo ficou como .env.txt em vez de .env;
                - o .env ficou fora da pasta demo;
                - ficaram os valores de exemplo (SUA-REGIAO, SUA-SENHA-DO-BANCO).

                Para rodar sem o Supabase, usando um banco local de teste:
                  .\\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=local"
                =====================================================================
                """);
    }
}
