package jan.jan.trouble_ticket_service.controller;

import jan.jan.trouble_ticket_service.model.Note;
import jan.jan.trouble_ticket_service.model.NoteCreateRequest;
import jan.jan.trouble_ticket_service.service.TroubleTicketNoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/api/v1") //TODO v{version}
@RequiredArgsConstructor
public class TroubleTicketNoteController {

    private final TroubleTicketNoteService noteService;

    @PostMapping(path = "/troubleTicket/{id}/note")
    public Note createNote(@PathVariable String id, @RequestBody NoteCreateRequest request) {
        return noteService.createNote("ACME", id, request);
    }

}
