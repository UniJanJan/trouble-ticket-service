package jan.jan.trouble_ticket_service.enums;

import com.fasterxml.jackson.annotation.JsonValue;

import java.io.Serializable;

public enum TroubleTicketCloseStatus implements Serializable {
    CLOSED;

    @JsonValue
    public String getValue() {
        return name().toLowerCase();
    }

}
