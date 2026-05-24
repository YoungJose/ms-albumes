package com.musicstore.albumes.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

// ═══════════════════════════════════════════════════
// RestTemplateConfig.java
// Configura el bean RestTemplate para comunicación
// HTTP entre microservicios.
//
// @Configuration: marca esta clase como fuente de
//   definiciones de beans de Spring.
// @Bean: el método retorna un objeto que Spring
//   gestionará en su contenedor IoC.
// ═══════════════════════════════════════════════════

@Configuration
public class RestTemplateConfig {

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

}
