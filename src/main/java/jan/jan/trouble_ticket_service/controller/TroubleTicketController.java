package jan.jan.trouble_ticket_service.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jan.jan.trouble_ticket_service.model.TroubleTicket;
import jan.jan.trouble_ticket_service.model.TroubleTicketCloseRequest;
import jan.jan.trouble_ticket_service.model.TroubleTicketCreateRequest;
import jan.jan.trouble_ticket_service.model.TroubleTicketSummary;
import jan.jan.trouble_ticket_service.service.TroubleTicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Validated
@RestController
@RequestMapping(path = "/api/v1/troubleTicket") //TODO v{version}
@RequiredArgsConstructor
public class TroubleTicketController {

    private final TroubleTicketService ticketService;

    @PostMapping
    public @NotNull TroubleTicket createTicket(@Valid @RequestBody TroubleTicketCreateRequest request) {
        return ticketService.createTicket("ACME", request);
    }

    @GetMapping
    public @NotNull List<TroubleTicketSummary> getTickets() {
        return ticketService.getTickets("ACME");
    }

    @GetMapping(path = "/{id}")
    public @NotNull TroubleTicket getTicket(@PathVariable String id) {
        return ticketService.getTicket("ACME", id);
    }

    @PatchMapping(path = "/{id}")
    public @NotNull TroubleTicket closeTicket(@PathVariable String id,
                                              @Valid @RequestBody TroubleTicketCloseRequest request) {
        return ticketService.closeTicket("ACME", id);
    }

}
