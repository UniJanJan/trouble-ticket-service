package jan.jan.trouble_ticket_service.enums;

import java.io.Serializable;

public enum TroubleTicketStatus implements Serializable {
    NEW,
    ACKNOWLEDGED,
    IN_PROGRESS,
    RESOLVED,
    CLOSED,
    REJECTED
}
