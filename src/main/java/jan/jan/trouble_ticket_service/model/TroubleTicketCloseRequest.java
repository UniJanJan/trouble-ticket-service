package jan.jan.trouble_ticket_service.model;

import jakarta.validation.constraints.NotNull;
import jan.jan.trouble_ticket_service.enums.TroubleTicketCloseStatus;
import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TroubleTicketCloseRequest implements Serializable {

    @NotNull(message = "Pole 'status' musi mieć wartość.")
    private TroubleTicketCloseStatus status;

}
