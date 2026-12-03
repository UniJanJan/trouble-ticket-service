package jan.jan.trouble_ticket_service.service;

import jan.jan.trouble_ticket_service.model.CreationResponse;
import jan.jan.trouble_ticket_service.model.TroubleTicket;
import jan.jan.trouble_ticket_service.model.TroubleTicketCreateRequest;
import jan.jan.trouble_ticket_service.model.TroubleTicketSummary;

import java.util.List;

public interface TroubleTicketService {

    CreationResponse<TroubleTicket> createTicket(TroubleTicketCreateRequest request);

    List<TroubleTicketSummary> getTickets();

    TroubleTicket getTicket(String canonicalId);

    TroubleTicket closeTicket(String canonicalId);

}
