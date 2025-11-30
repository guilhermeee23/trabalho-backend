package br.unipar.trabalhobackend.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(info = @Info(title = "Gerenciamento de notas", version = "1.0", description = "API de gerenciamento escolar"))
public class OpenAPIConfig {
}