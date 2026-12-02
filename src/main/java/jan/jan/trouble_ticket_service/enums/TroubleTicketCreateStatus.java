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

    @JsonCreator
    public static TroubleTicketCreateStatus fromValue(String value) {
        return valueOf(value.toUpperCase()); // TODO
//        return Arrays.stream(values())
//                .filter(status -> status.getValue().equals(value))
//                .findFirst()
//                .orElseThrow(() -> new IllegalArgumentException(
//                        "Unknown role: " + value
//                ));
//                .orElseThrow(() -> new MethodArgumentNotValidException(null, new MapBindingResult())
//                        "Unknown role: " + value
//                );
    }

}
