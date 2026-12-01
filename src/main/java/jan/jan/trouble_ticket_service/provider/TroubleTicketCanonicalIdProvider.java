package jan.jan.trouble_ticket_service.provider;

public interface TroubleTicketCanonicalIdProvider {

    String generateId(String tenantId, Integer year);

}
