package jan.jan.trouble_ticket_service.provider;

public interface TenantIdProvider {

    String getTenantId();

    void setTenantId(String tenantId);

    void resetTenantId();

}
