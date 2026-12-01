package jan.jan.trouble_ticket_service.controller;

import jan.jan.trouble_ticket_service.model.TroubleTicket;
import jan.jan.trouble_ticket_service.model.TroubleTicketCreateRequest;
import jan.jan.trouble_ticket_service.service.TroubleTicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/v1") //TODO v{version}
@RequiredArgsConstructor
public class TroubleTicketController {

    private final TroubleTicketService troubleTicketService;

    @PostMapping(path = "/troubleTicket")
    public TroubleTicket createTroubleTicket(@RequestBody TroubleTicketCreateRequest request) {
        return troubleTicketService.createTroubleTicket("ACME", request);
    }

}
