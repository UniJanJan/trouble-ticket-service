package jan.jan.trouble_ticket_service.repository;

import jan.jan.trouble_ticket_service.entity.TroubleTicketNoteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TroubleTicketNoteRepository extends JpaRepository<TroubleTicketNoteEntity, Long> {
}
