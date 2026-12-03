package jan.jan.trouble_ticket_service.provider;

import org.hibernate.context.spi.CurrentTenantIdentifierResolver;

public interface TenantIdProvider extends CurrentTenantIdentifierResolver<String> {

    void setTenantId(String tenantId);

    void resetTenantId();

}
