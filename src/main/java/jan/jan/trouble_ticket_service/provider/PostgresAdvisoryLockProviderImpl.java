package jan.jan.trouble_ticket_service.provider;

import com.google.common.hash.HashFunction;
import com.google.common.hash.Hashing;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;


@Component
@RequiredArgsConstructor
public class PostgresAdvisoryLockProviderImpl implements AdvisoryLockProvider {

    private static final HashFunction HASHER = Hashing.murmur3_128();

    private final JdbcTemplate jdbcTemplate;
    private final TenantIdProvider tenantIdProvider;

    @Override
    @Transactional(propagation = Propagation.MANDATORY)
    public void lock(Object id) {
        jdbcTemplate.query(
                "SELECT pg_advisory_xact_lock(?)",
                ps -> ps.setLong(1, getLockKey(id)),
                rs -> null
        );
    }

    private long getLockKey(Object id) {
        String hashable = tenantIdProvider.resolveCurrentTenantIdentifier() + ":" + id;
        return HASHER.hashString(hashable, StandardCharsets.UTF_8).asLong();
    }

}
