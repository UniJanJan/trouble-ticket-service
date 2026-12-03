package jan.jan.trouble_ticket_service.exception;

import jan.jan.trouble_ticket_service.enums.ExceptionType;
import lombok.Getter;

@Getter
public class TroubleTicketServiceException extends RuntimeException {

    private final ExceptionType type;
    private final Object[] params;

    public TroubleTicketServiceException(ExceptionType type, Object ...params) {
        this.type = type;
        this.params = params;
    }

    @Override
    public String getMessage() {
        return String.format(this.type.getMessage(), this.params);
    }
}
