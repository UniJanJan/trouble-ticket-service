package jan.jan.trouble_ticket_service.mapper;

import jan.jan.trouble_ticket_service.entity.TroubleTicketEntity;
import jan.jan.trouble_ticket_service.model.Note;
import jan.jan.trouble_ticket_service.model.TroubleTicket;
import org.springframework.stereotype.Component;

@Component
public class TroubleTicketMapperImpl {

    public TroubleTicket toDto(TroubleTicketEntity entity) {
        return TroubleTicket.builder()
                .canonicalId(entity.getCanonicalId())
                .externalId(entity.getExternalId())
                .serviceId(entity.getServiceId())
                .description(entity.getDescription())
                .status(entity.getStatus())
                .notes(entity.getNotes().stream()
                        .map(note -> Note.builder()
                                .canonicalId(note.getCanonicalId())
                                .text(note.getText())
                                .creationDate(note.getCreationTimestamp())
                                .build())
                        .toList())
                .build();
    }

}
