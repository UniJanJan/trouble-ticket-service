package jan.jan.trouble_ticket_service.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ExceptionType {

    TROUBLE_TICKET_NOT_FOUND("Trouble ticket with id %s not found.");

    private final String message;

}
