package employee_managment_system.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {
	
	@Bean
	public OpenAPI employeeManagementOpenAPI() {
		return new OpenAPI()
				.info(new Info()
						.title("Employee Management System API")
						.description("REST API documentation for Employee Management System")
						.version("1.0.0"));
	}

}

