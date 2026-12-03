package jan.jan.trouble_ticket_service.repository;

import jan.jan.trouble_ticket_service.entity.TroubleTicketCounterEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TroubleTicketCounterRepository extends JpaRepository<TroubleTicketCounterEntity, Long> {

    Optional<TroubleTicketCounterEntity> findByYear(Integer year);

}
