package jan.jan.trouble_ticket_service.provider;

import org.springframework.stereotype.Component;

@Component
class TenantIdProviderImpl implements TenantIdProvider {

    private final ThreadLocal<String> tenantId = new ThreadLocal<>();

    @Override
    public String getTenantId() {
        return this.tenantId.get();
    }

    @Override
    public void setTenantId(String tenantId) {
        this.tenantId.set(tenantId);
    }

    @Override
    public void resetTenantId() {
        this.tenantId.remove();
    }
}
