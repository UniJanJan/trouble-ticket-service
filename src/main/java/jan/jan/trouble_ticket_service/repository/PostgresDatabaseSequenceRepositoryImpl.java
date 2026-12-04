package jan.jan.trouble_ticket_service.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import static java.util.Objects.requireNonNull;

@Repository
@RequiredArgsConstructor
class PostgresDatabaseSequenceRepositoryImpl implements DatabaseSequenceRepository {

    private final JdbcTemplate jdbcTemplate;

    @Override
    public boolean isSequencePresent(String name) {

        return Boolean.TRUE.equals(jdbcTemplate.queryForObject("""
            SELECT EXISTS (
                SELECT 1
                FROM pg_sequences
                WHERE schemaname = current_schema()
                AND sequencename = ?)
            """, Boolean.class, name));

    }

    @Override
    public void createSequenceIfNotExist(String name,
                                         long initialValue,
                                         long incrementBy,
                                         long cacheSize) {
        validateSequenceName(name);

        jdbcTemplate.execute("""
                CREATE SEQUENCE IF NOT EXISTS %s
                START WITH %d
                INCREMENT BY %d
                CACHE %d;
                """.formatted(name, initialValue, incrementBy, cacheSize));
    }

    @Override
    public long getNextSequenceValue(String name) {

        validateSequenceName(name);

        return requireNonNull(jdbcTemplate.queryForObject("""
                SELECT nextval('%s')
                """.formatted(name),
                Long.class));

    }

    private void validateSequenceName(String name) {
        if (!name.matches("[a-zA-Z_][a-zA-Z0-9_]{0,62}")) {
            throw new IllegalArgumentException("Invalid sequence name");
        }
    }

}
