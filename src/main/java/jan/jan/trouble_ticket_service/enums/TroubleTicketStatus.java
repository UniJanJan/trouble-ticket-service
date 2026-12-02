package jan.jan.trouble_ticket_service.enums;

import com.fasterxml.jackson.annotation.JsonValue;

import java.io.Serializable;

public enum TroubleTicketStatus implements Serializable {
    NEW,
    ACKNOWLEDGED,
    IN_PROGRESS,
    RESOLVED,
    CLOSED,
    REJECTED;

    @JsonValue
    public String getValue() {
        return name().toLowerCase();
    }

}
