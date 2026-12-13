package com.example.demo.config;

import com.example.demo.dragon.Elemento;
import com.example.demo.dragon.Fonte;
import com.example.demo.dragon.Raridade;
import org.springframework.context.annotation.Configuration;
import org.springframework.format.FormatterRegistry;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    /**
     * Libera o consumo da API por um front-end rodando em outra origem (localhost:3000 etc.).
     * Em produção, troque {@code allowedOriginPatterns} pelos domínios do seu site.
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOriginPatterns("*")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*");
    }

    /**
     * Faz os parâmetros da busca aceitarem "fogo", "Fogo", "FOGO" ou "agua".
     */
    @Override
    public void addFormatters(FormatterRegistry registry) {
        registry.addConverter(String.class, Elemento.class, Elemento::de);
        registry.addConverter(String.class, Raridade.class, Raridade::de);
        registry.addConverter(String.class, Fonte.class, Fonte::de);
    }
}
