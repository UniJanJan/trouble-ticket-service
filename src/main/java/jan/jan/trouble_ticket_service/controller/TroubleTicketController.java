package jan.jan.trouble_ticket_service.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jan.jan.trouble_ticket_service.model.*;
import jan.jan.trouble_ticket_service.service.TroubleTicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

import static org.springframework.http.HttpStatus.*;

@Validated
@RestController
@RequestMapping(path = "/api/v1/troubleTicket") //TODO v{version}
@RequiredArgsConstructor
public class TroubleTicketController {

    private final TroubleTicketService ticketService;

    @PostMapping
    public @NotNull ResponseEntity<TroubleTicket> createTicket(@Valid @RequestBody TroubleTicketCreateRequest request) {
        var serviceResponse = ticketService.createTicket(request);
        var location = getLocation(serviceResponse.getBody().getCanonicalId());
        return toResponseEntity(serviceResponse, location);
    }

    private URI getLocation(String id) {
        return ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(id)
                .toUri();
    }

    private <T> ResponseEntity<T> toResponseEntity(CreationResponse<T> serviceResponse, URI location) {
        HttpStatus status = serviceResponse.isAlreadyCreated() ? OK : CREATED;
        return ResponseEntity
                .status(status)
                .location(location)
                .body(serviceResponse.getBody());
    }

    @GetMapping
    public @NotNull List<TroubleTicketSummary> getTickets() {
        return ticketService.getTickets();
    }

    @GetMapping(path = "/{id}")
    public @NotNull TroubleTicket getTicket(@PathVariable String id) {
        return ticketService.getTicket(id);
    }

    @PatchMapping(path = "/{id}")
    public @NotNull TroubleTicket closeTicket(@PathVariable String id,
                                              @Valid @RequestBody TroubleTicketCloseRequest request) {
        return ticketService.closeTicket(id);
    }

}
