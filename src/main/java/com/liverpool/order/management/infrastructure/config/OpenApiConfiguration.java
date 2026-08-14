package com.liverpool.order.management.infrastructure.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Liverpool Order Management API",
                version = "1.0.0",
                description = """
                        REST API for managing users and searching
                        orders and product items.
                        """,
                contact = @Contact(
                        name = "Order Management Team"
                )
        )
)
public class OpenApiConfiguration {
}
