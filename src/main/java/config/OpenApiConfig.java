package config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Система управління прокатом велосипедів (BikeShare) API")
                        .version("1.0.0")
                        .description("Backend-сервіс для автоматизації прокату велосипедів. " +
                                "Додаток дозволяє керувати користувачами, відстежувати стан велосипедів, " +
                                "контролювати поїздки та завантаженість станцій прокату. " +
                                "Розроблено на базі Spring Boot, Spring Data JPA та PostgreSQL.")
                        .contact(new Contact()
                                .name("Кафедра інформаційних систем, ОНПУ")
                                .email("9234884@stud.op.edu.ua")));
    }
}