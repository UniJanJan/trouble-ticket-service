package jan.jan.trouble_ticket_service.provider;

import jan.jan.trouble_ticket_service.repository.DatabaseSequenceRepository;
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
    public final static char TROUBLE_TICKET_CANONICAL_ID_SEPARATOR = '-';
    public final static short TROUBLE_TICKET_CANONICAL_ID_SUFFIX_LENGTH = 6;

    public final static String TROUBLE_TICKET_CANONICAL_ID_SEQUENCE_NAME_FORMAT = "sq_tt_cid_%s_%d";
    public final static long NEW_SEQUENCE_INITIAL_VALUE = 1;
    public final static long NEW_SEQUENCE_INCREMENT_BY = 1;
    public final static long NEW_SEQUENCE_CACHE_SIZE = 1;

    private final TenantIdProvider tenantIdProvider;
    private final DatabaseSequenceRepository sequenceRepository;

    @Override
    @Transactional(propagation = Propagation.MANDATORY)
    public String generateId(int year) {
        String sequenceName = buildSequenceName(year);

        if (!sequenceRepository.isSequencePresent(sequenceName)) {
            sequenceRepository.createSequenceIfNotExist(
                    sequenceName,
                    NEW_SEQUENCE_INITIAL_VALUE,
                    NEW_SEQUENCE_INCREMENT_BY,
                    NEW_SEQUENCE_CACHE_SIZE);
        }

        long newId = sequenceRepository.getNextSequenceValue(sequenceName);
        return createCanonicalId(year, newId);
    }

    private String buildSequenceName(int year) {
        String tenantId = tenantIdProvider.resolveCurrentTenantIdentifier();
        return TROUBLE_TICKET_CANONICAL_ID_SEQUENCE_NAME_FORMAT.formatted(tenantId, year);
    }

    private String createCanonicalId(int year, long newId) {
        String suffix = StringUtils.leftPad(Long.toString(newId),
                TROUBLE_TICKET_CANONICAL_ID_SUFFIX_LENGTH, '0');

        return StringUtils.join(
                List.of(TROUBLE_TICKET_CANONICAL_ID_PREFIX, Integer.toString(year), suffix),
                TROUBLE_TICKET_CANONICAL_ID_SEPARATOR);
    }

}
