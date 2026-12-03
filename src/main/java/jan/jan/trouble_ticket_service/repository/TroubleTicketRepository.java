package jan.jan.trouble_ticket_service.repository;

import jan.jan.trouble_ticket_service.entity.TroubleTicketEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TroubleTicketRepository extends JpaRepository<TroubleTicketEntity, Long> {

    Optional<TroubleTicketEntity> findByCanonicalId(String canonicalId);

    Optional<TroubleTicketEntity> findByExternalId(String externalId);

}
