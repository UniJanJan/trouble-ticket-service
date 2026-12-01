package jan.jan.trouble_ticket_service.controller;

import jan.jan.trouble_ticket_service.model.TroubleTicket;
import jan.jan.trouble_ticket_service.model.TroubleTicketCreateRequest;
import jan.jan.trouble_ticket_service.model.TroubleTicketSummary;
import jan.jan.trouble_ticket_service.service.TroubleTicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/v1/troubleTicket") //TODO v{version}
@RequiredArgsConstructor
public class TroubleTicketController {

    private final TroubleTicketService ticketService;

    @PostMapping
    public TroubleTicket createTicket(@RequestBody TroubleTicketCreateRequest request) {
        return ticketService.createTicket("ACME", request);
    }

    @GetMapping
    public List<TroubleTicketSummary> getTickets() {
        return ticketService.getTickets("ACME");
    }

    @GetMapping(path = "/{id}")
    public TroubleTicket getTicket(@PathVariable String id) {
        return ticketService.getTicket("ACME", id);
    }

}
