package jan.jan.trouble_ticket_service.provider;

import jan.jan.trouble_ticket_service.entity.TroubleTicketEntity;

public interface TroubleTicketNoteCanonicalIdProvider {

    String generateId(TroubleTicketEntity ticketEntity);

}
