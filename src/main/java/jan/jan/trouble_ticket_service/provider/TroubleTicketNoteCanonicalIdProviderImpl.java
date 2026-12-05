package jan.jan.trouble_ticket_service.provider;

import jan.jan.trouble_ticket_service.entity.TroubleTicketEntity;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
class TroubleTicketNoteCanonicalIdProviderImpl implements TroubleTicketNoteCanonicalIdProvider {

    public final static String TROUBLE_TICKET_NOTE_CANONICAL_ID_PREFIX = "NOTE";
    public final static char TROUBLE_TICKET_NOTE_CANONICAL_ID_SEPARATOR = '-';
    public final static short TROUBLE_TICKET_NOTE_CANONICAL_ID_SUFFIX_LENGTH = 6;


    @Override
    @Transactional(propagation = Propagation.MANDATORY)
    public String generateId(TroubleTicketEntity ticketEntity) {
        Integer newId = ticketEntity.incrementAndGetNotesCounter();
        return createCanonicalId(newId);
    }

    private String createCanonicalId(Integer newId) {
        String suffix = StringUtils.leftPad(newId.toString(),
                TROUBLE_TICKET_NOTE_CANONICAL_ID_SUFFIX_LENGTH, '0');

        return StringUtils.join(
                List.of(TROUBLE_TICKET_NOTE_CANONICAL_ID_PREFIX, suffix),
                TROUBLE_TICKET_NOTE_CANONICAL_ID_SEPARATOR);
    }

}
