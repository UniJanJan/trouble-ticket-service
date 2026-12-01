package jan.jan.trouble_ticket_service.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jan.jan.trouble_ticket_service.model.Note;
import jan.jan.trouble_ticket_service.model.NoteCreateRequest;
import jan.jan.trouble_ticket_service.service.TroubleTicketNoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequestMapping(path = "/api/v1") //TODO v{version}
@RequiredArgsConstructor
public class TroubleTicketNoteController {

    private final TroubleTicketNoteService noteService;

    @PostMapping(path = "/troubleTicket/{id}/note")
    public @NotNull Note createNote(@PathVariable String id,
                                    @Valid @RequestBody NoteCreateRequest request) {
        return noteService.createNote("ACME", id, request);
    }

}
