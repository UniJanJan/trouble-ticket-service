package jan.jan.trouble_ticket_service.configuration;

import jan.jan.trouble_ticket_service.provider.TenantIdProvider;
import org.springframework.boot.hibernate.autoconfigure.HibernatePropertiesCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HibernateConfiguration {

    @Bean
    public HibernatePropertiesCustomizer hibernatePropertiesCustomizer(
            TenantIdProvider provider) {

        return properties -> properties.put(
                "hibernate.tenant_identifier_resolver", provider
        );
    }

}
