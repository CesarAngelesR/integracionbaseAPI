package es.dsrroma.school.springboot.integracionbase.seguridad.jwt;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;

@Configuration
@OpenAPIDefinition(
	info = @Info(
		title = "API Reuniones",
		version = "1.0",
		description = "API para autenticación y autorización de usuarios"
	), security = @SecurityRequirement(name = "bearerAuth")
)

@SecurityScheme(name = "bearerAuth", type = SecuritySchemeType.HTTP, scheme = "bearer", bearerFormat="JWT")

public class OpenApiConfg {

}
