package jan.jan.trouble_ticket_service.service;

import jan.jan.trouble_ticket_service.entity.TroubleTicketEntity;
import jan.jan.trouble_ticket_service.entity.TroubleTicketNoteEntity;
import jan.jan.trouble_ticket_service.enums.TroubleTicketStatus;
import jan.jan.trouble_ticket_service.model.Note;
import jan.jan.trouble_ticket_service.model.TroubleTicket;
import jan.jan.trouble_ticket_service.model.TroubleTicketCreateRequest;
import jan.jan.trouble_ticket_service.provider.TroubleTicketCanonicalIdProvider;
import jan.jan.trouble_ticket_service.provider.TroubleTicketNoteCanonicalIdProvider;
import jan.jan.trouble_ticket_service.repository.TroubleTicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.ZoneId;
import java.time.ZonedDateTime;

@Service
@RequiredArgsConstructor
class TroubleTicketServiceImpl implements TroubleTicketService {

    private final TroubleTicketRepository ticketRepository;
    private final TroubleTicketCanonicalIdProvider ticketCanonicalIdProvider;
    private final TroubleTicketNoteCanonicalIdProvider noteCanonicalIdProvider;

    @Override
    @Transactional
    public TroubleTicket createTroubleTicket(String tenantId, TroubleTicketCreateRequest request) {
        ZonedDateTime timestamp = ZonedDateTime.now(ZoneId.of("Europe/Warsaw")); // TODO

        TroubleTicketEntity ticketToSave = TroubleTicketEntity.builder()
                .tenantId(tenantId)
                .canonicalId(ticketCanonicalIdProvider.generateId(tenantId, timestamp.getYear()))
                .externalId(request.getExternalId())
                .serviceId(request.getServiceId())
                .description(request.getDescription())
                .status(TroubleTicketStatus.valueOf(request.getStatus().name()))
                .build();

        ticketToSave.addNote(TroubleTicketNoteEntity.builder()
                .canonicalId(noteCanonicalIdProvider.generateId(ticketToSave))
                .text(request.getNote())
                .creationTimestamp(timestamp)
                .build());

        TroubleTicketEntity savedTicket = ticketRepository.saveAndFlush(ticketToSave);

        return TroubleTicket.builder()
                .canonicalId(savedTicket.getCanonicalId())
                .externalId(savedTicket.getExternalId())
                .serviceId(savedTicket.getServiceId())
                .description(savedTicket.getDescription())
                .status(savedTicket.getStatus())
                .notes(savedTicket.getNotes().stream()
                        .map(note -> Note.builder()
                                .canonicalId(note.getCanonicalId())
                                .text(note.getText())
                                .creationDate(note.getCreationTimestamp())
                                .build())
                        .toList())
                .build();
    }

}
