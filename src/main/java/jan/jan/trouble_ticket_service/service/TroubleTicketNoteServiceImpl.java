package jan.jan.trouble_ticket_service.service;

import jan.jan.trouble_ticket_service.entity.TroubleTicketEntity;
import jan.jan.trouble_ticket_service.entity.TroubleTicketNoteEntity;
import jan.jan.trouble_ticket_service.enums.ExceptionType;
import jan.jan.trouble_ticket_service.exception.TroubleTicketServiceException;
import jan.jan.trouble_ticket_service.model.Note;
import jan.jan.trouble_ticket_service.model.NoteCreateRequest;
import jan.jan.trouble_ticket_service.provider.TroubleTicketNoteCanonicalIdProvider;
import jan.jan.trouble_ticket_service.repository.TroubleTicketNoteRepository;
import jan.jan.trouble_ticket_service.repository.TroubleTicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.ZoneId;
import java.time.ZonedDateTime;

@Service
@RequiredArgsConstructor
class TroubleTicketNoteServiceImpl implements TroubleTicketNoteService {

    private final TroubleTicketNoteRepository noteRepository;
    private final TroubleTicketRepository ticketRepository;
    private final TroubleTicketNoteCanonicalIdProvider noteCanonicalIdProvider;


    @Override
    @Transactional
    public Note createNote(String canonicalId, NoteCreateRequest request) {
        TroubleTicketEntity ticketEntity = ticketRepository.findByCanonicalId(canonicalId)
                .orElseThrow(() -> new TroubleTicketServiceException(ExceptionType.TROUBLE_TICKET_NOT_FOUND, canonicalId));

        ZonedDateTime timestamp = ZonedDateTime.now(ZoneId.of("Europe/Warsaw")); // TODO

        TroubleTicketNoteEntity noteToSave = TroubleTicketNoteEntity.builder()
                .troubleTicket(ticketEntity)
                .canonicalId(noteCanonicalIdProvider.generateId(ticketEntity))
                .text(request.getText())
                .creationTimestamp(timestamp)
                .build();

        TroubleTicketNoteEntity savedNote = noteRepository.saveAndFlush(noteToSave);

        return Note.builder()
                .canonicalId(savedNote.getCanonicalId())
                .text(savedNote.getText())
                .creationDate(savedNote.getCreationTimestamp())
                .build();
    }

}
