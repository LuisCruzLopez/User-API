package com.chakray.user_api.config;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;

@Configuration
@OpenAPIDefinition(info = @Info(title = "User API", version = "1.0", description = "API para la gestión de usuarios", contact = @Contact(name = "Luis Fernando de la Cruz Lopez", email = "luis.cruz@aulavirtual.umar.mx")), servers = {
                @Server(description = "Dev Server", url = "http://localhost:8080")
})
public class SwaggerConfig {

}
