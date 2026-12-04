package jan.jan.trouble_ticket_service.provider;

import org.springframework.stereotype.Component;

import java.util.Optional;

import static java.util.Objects.nonNull;

@Component
public class TenantIdProviderImpl implements TenantIdProvider {

    private final ThreadLocal<String> tenantId = new ThreadLocal<>();

    @Override
    public void setTenantId(String tenantId) {
        if (nonNull(this.tenantId.get()))
            throw new IllegalStateException("Invalid attempt to change tenant ID!");

        this.tenantId.set(tenantId);
    }

    @Override
    public void resetTenantId() {
        this.tenantId.remove();
    }

    @Override
    public String resolveCurrentTenantIdentifier() {
        String tenantId = Optional.ofNullable(this.tenantId.get()).orElse("CONFIG");
        System.out.println("Resolved current tenant ID: " + tenantId);
        return tenantId;
    }

    @Override
    public boolean validateExistingCurrentSessions() {
        return true;
    }
}
