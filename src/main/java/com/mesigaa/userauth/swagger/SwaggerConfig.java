package com.mesigaa.userauth.swagger;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI gamesApi() {
        return new OpenAPI()
                .components(new Components().addSecuritySchemes("security", securityScheme()))
                .info(new Info()
                        .title("USUARIO API REST")
                        .description("""
                                API REST de Usuario
                                
                                Esta API é responsável por todo o fluxo de acesso ao sistema acadêmico:
                               
                                **Cadastro** para criação de conta com dados acadêmicos e **Autenticação** para Login para geração de Token JWT.
                            
                                """)
                        .version("1.0"));
    }

    private SecurityScheme securityScheme() {
        return new SecurityScheme()
                .description("Insira um bearer token válido para ser autenticado")
                .type(SecurityScheme.Type.HTTP)
                .in(SecurityScheme.In.HEADER)
                .scheme("bearer")
                .bearerFormat("JWT")
                .name("security");
    }

}
