package jan.jan.trouble_ticket_service.repository;

import jan.jan.trouble_ticket_service.entity.TroubleTicketCounterEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TroubleTicketCounterRepository extends JpaRepository<TroubleTicketCounterEntity, TroubleTicketCounterEntity.Id> {

}
