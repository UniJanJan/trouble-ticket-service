package jan.jan.trouble_ticket_service.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.Map;

@ConfigurationProperties(prefix = "app.errors")
public record ErrorProperties(Map<String, Property> properties) {
    public record Property(
            int status,
            String message
    ) {}
}
