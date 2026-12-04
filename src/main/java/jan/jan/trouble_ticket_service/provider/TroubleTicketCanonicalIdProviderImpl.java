package jan.jan.trouble_ticket_service.provider;

import jan.jan.trouble_ticket_service.entity.TroubleTicketCounterEntity;
import jan.jan.trouble_ticket_service.repository.TroubleTicketCounterRepository;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Component
@RequiredArgsConstructor
class TroubleTicketCanonicalIdProviderImpl implements TroubleTicketCanonicalIdProvider {

    public final static String TROUBLE_TICKET_CANONICAL_ID_PREFIX = "TT";
    public final static char TROUBLE_TICKET_CANONICAL_ID_SEPARATOR = '_';
    public final static short TROUBLE_TICKET_CANONICAL_ID_SUFFIX_LENGTH = 6;

    private final TroubleTicketCounterRepository counterRepository;

    @Override
    @Transactional(propagation = Propagation.MANDATORY)
    public String generateId(Integer year) {
        Integer newId = this.incrementAndGetCounterValue(year);
        return createCanonicalId(year, newId);
    }

    private Integer incrementAndGetCounterValue(Integer year) {
        var counter = getExistingOrCreateNewCounter(year);
        return counter.incrementAndGet();
    }

    private TroubleTicketCounterEntity getExistingOrCreateNewCounter(Integer year) {
        return counterRepository.findByYear(year)
                .orElseGet(() -> counterRepository.saveAndFlush(buildStartingCounter(year)));
    }

    private TroubleTicketCounterEntity buildStartingCounter(Integer year) {
        return TroubleTicketCounterEntity.builder()
                .year(year)
                .value(0)
                .build();
    }

    private String createCanonicalId(Integer year, Integer newId) {
        String suffix = StringUtils.leftPad(newId.toString(),
                TROUBLE_TICKET_CANONICAL_ID_SUFFIX_LENGTH, '0');

        return StringUtils.join(
                List.of(TROUBLE_TICKET_CANONICAL_ID_PREFIX, year.toString(), suffix),
                TROUBLE_TICKET_CANONICAL_ID_SEPARATOR);
    }

}
