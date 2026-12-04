package jan.jan.trouble_ticket_service.service;

import jan.jan.trouble_ticket_service.entity.TroubleTicketEntity;
import jan.jan.trouble_ticket_service.entity.TroubleTicketNoteEntity;
import jan.jan.trouble_ticket_service.enums.ExceptionType;
import jan.jan.trouble_ticket_service.enums.TroubleTicketStatus;
import jan.jan.trouble_ticket_service.exception.TroubleTicketServiceException;
import jan.jan.trouble_ticket_service.mapper.TroubleTicketMapperImpl;
import jan.jan.trouble_ticket_service.model.CreationResponse;
import jan.jan.trouble_ticket_service.model.TroubleTicket;
import jan.jan.trouble_ticket_service.model.TroubleTicketCreateRequest;
import jan.jan.trouble_ticket_service.model.TroubleTicketSummary;
import jan.jan.trouble_ticket_service.provider.TroubleTicketCanonicalIdProvider;
import jan.jan.trouble_ticket_service.provider.TroubleTicketNoteCanonicalIdProvider;
import jan.jan.trouble_ticket_service.repository.TroubleTicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
class TroubleTicketServiceImpl implements TroubleTicketService {

    private final TroubleTicketRepository ticketRepository;
    private final TroubleTicketCanonicalIdProvider ticketCanonicalIdProvider;
    private final TroubleTicketNoteCanonicalIdProvider noteCanonicalIdProvider;

    private final TroubleTicketMapperImpl ticketMapper; // TODO

    @Override
    @Transactional
    public CreationResponse<TroubleTicket> createTicket(TroubleTicketCreateRequest request) {
        Optional<TroubleTicketEntity> existingTicket = ticketRepository.findByExternalId(request.getExternalId());
        if (existingTicket.isPresent()) {
            return CreationResponse.alreadyCreated(ticketMapper.toDto(existingTicket.get()));
        } else {
            var newTicket = createNewTicket(request);
            return CreationResponse.newlyCreated(ticketMapper.toDto(newTicket));
        }
    }

    private TroubleTicketEntity createNewTicket(TroubleTicketCreateRequest request) {
        ZonedDateTime timestamp = ZonedDateTime.now(ZoneId.of("Europe/Warsaw")); // TODO

        TroubleTicketEntity ticketToSave = TroubleTicketEntity.builder()
                .canonicalId(ticketCanonicalIdProvider.generateId(timestamp.getYear()))
                .externalId(request.getExternalId())
                .serviceId(request.getServiceId())
                .description(request.getDescription())
                .status(TroubleTicketStatus.ACKNOWLEDGED)
                .build();

        ticketToSave.addNote(TroubleTicketNoteEntity.builder()
                .canonicalId(noteCanonicalIdProvider.generateId(ticketToSave))
                .text(request.getNote())
                .creationTimestamp(timestamp)
                .build());

        return ticketRepository.saveAndFlush(ticketToSave);
    }

    @Override
    public List<TroubleTicketSummary> getTickets() {
        return ticketRepository.findAll().stream()
                .map(ticket -> TroubleTicketSummary.builder()
                        .externalId(ticket.getExternalId())
                        .serviceId(ticket.getServiceId())
                        .status(ticket.getStatus())
                        .description(ticket.getDescription())
                        .build())
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public TroubleTicket getTicket(String canonicalId) {
        TroubleTicketEntity ticketEntity = ticketRepository.findByCanonicalId(canonicalId)
                .orElseThrow(() -> new TroubleTicketServiceException(ExceptionType.TROUBLE_TICKET_NOT_FOUND, canonicalId));
        return ticketMapper.toDto(ticketEntity);
    }

    @Override
    @Transactional
    public TroubleTicket closeTicket(String canonicalId) {
        TroubleTicketEntity ticketEntity = ticketRepository.findByCanonicalId(canonicalId)
                .orElseThrow(() -> new TroubleTicketServiceException(ExceptionType.TROUBLE_TICKET_NOT_FOUND, canonicalId));
        ticketEntity.setStatus(TroubleTicketStatus.CLOSED);
        return ticketMapper.toDto(ticketEntity);
    }

}
