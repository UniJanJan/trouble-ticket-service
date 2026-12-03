package jan.jan.trouble_ticket_service.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.io.Serializable;

public enum TroubleTicketCreateStatus implements Serializable {
    NEW;

    @JsonValue
    public String getValue() {
        return name().toLowerCase();
    }

}
