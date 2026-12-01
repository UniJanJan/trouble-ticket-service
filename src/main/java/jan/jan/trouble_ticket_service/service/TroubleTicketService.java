package jan.jan.trouble_ticket_service.service;

import jan.jan.trouble_ticket_service.model.TroubleTicket;
import jan.jan.trouble_ticket_service.model.TroubleTicketCreateRequest;
import jan.jan.trouble_ticket_service.model.TroubleTicketSummary;

import java.util.List;

public interface TroubleTicketService {

    TroubleTicket createTicket(String tenantId, TroubleTicketCreateRequest request);

    List<TroubleTicketSummary> getTickets(String tenantId);

    TroubleTicket getTicket(String tenantId, String canonicalId);

    TroubleTicket closeTicket(String tenantId, String canonicalId);

}
