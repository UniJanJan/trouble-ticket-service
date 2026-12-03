package jan.jan.trouble_ticket_service.service;

import jan.jan.trouble_ticket_service.model.Note;
import jan.jan.trouble_ticket_service.model.NoteCreateRequest;

public interface TroubleTicketNoteService {

    Note createNote(String canonicalId, NoteCreateRequest request);

}
