package jan.jan.trouble_ticket_service.provider;

import jan.jan.trouble_ticket_service.entity.TroubleTicketCounterEntity;
import jan.jan.trouble_ticket_service.repository.TroubleTicketCounterRepository;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Component
@RequiredArgsConstructor
class TroubleTicketCanonicalIdProviderImpl implements TroubleTicketCanonicalIdProvider {

    public final static String TROUBLE_TICKET_CANONICAL_ID_PREFIX = "TT";
    public final static char TROUBLE_TICKET_CANONICAL_ID_SEPARATOR = '_';
    public final static short TROUBLE_TICKET_CANONICAL_ID_SUFFIX_LENGTH = 6;

    public final TroubleTicketCounterRepository counterRepository;


    @Override
    @Transactional //TODO
    public String generateId(String tenantId, Integer year) {
        Integer newId = this.incrementAndGetCounterValue(tenantId, year);
        return createCanonicalId(year, newId);
    }

    private Integer incrementAndGetCounterValue(String tenantId, Integer year) {
        TroubleTicketCounterEntity counter = counterRepository.findById(TroubleTicketCounterEntity.Id.of(tenantId, year))
                .orElseGet(() -> counterRepository.saveAndFlush(TroubleTicketCounterEntity.builder()
                        .id(TroubleTicketCounterEntity.Id.of(tenantId, year))
                        .value(0)
                        .build()));

        return counter.incrementAndGet();
    }

    private String createCanonicalId(Integer year, Integer newId) {
        String suffix = StringUtils.leftPad(newId.toString(),
                TROUBLE_TICKET_CANONICAL_ID_SUFFIX_LENGTH, '0');

        return StringUtils.join(
                List.of(TROUBLE_TICKET_CANONICAL_ID_PREFIX, year.toString(), suffix),
                TROUBLE_TICKET_CANONICAL_ID_SEPARATOR);
    }

}
