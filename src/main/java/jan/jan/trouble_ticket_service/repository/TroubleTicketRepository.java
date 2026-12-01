package jan.jan.trouble_ticket_service.repository;

import jan.jan.trouble_ticket_service.entity.TroubleTicketEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TroubleTicketRepository extends JpaRepository<TroubleTicketEntity, Long> {

}
