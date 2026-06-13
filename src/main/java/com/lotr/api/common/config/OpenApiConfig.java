package com.lotr.api.common.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI lotrOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("The Lord of the Rings API")
                        .description("""
                                Open Source REST API providing comprehensive data about
                                J.R.R. Tolkien's Middle-earth universe.
                                
                                **Available resources:**
                                - 🧝 Characters with full biographies and relationships
                                - 🏰 Races of Middle-earth
                                - 🗺️ Locations and regions
                                - 🎬 Films and books
                                - 💍 Artifacts and items of power
                                
                                All resources are paginated and support filtering.
                                """)
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("LOTR API Contributors")
                                .url("https://github.com/your-org/lotr-api"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")))
                .servers(List.of(
                        new Server().url("https://lotr-api.info").description("Production"),
                        new Server().url("http://localhost:8080").description("Local development")
                ));
    }
}
