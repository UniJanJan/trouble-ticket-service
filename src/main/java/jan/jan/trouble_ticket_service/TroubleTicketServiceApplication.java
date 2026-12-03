package jan.jan.trouble_ticket_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class TroubleTicketServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(TroubleTicketServiceApplication.class, args);
	}

}
