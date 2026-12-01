package jan.jan.trouble_ticket_service.service;

import jan.jan.trouble_ticket_service.model.TroubleTicket;
import jan.jan.trouble_ticket_service.model.TroubleTicketCreateRequest;

public interface TroubleTicketService {

    TroubleTicket createTroubleTicket(String tenantId, TroubleTicketCreateRequest request);

}
