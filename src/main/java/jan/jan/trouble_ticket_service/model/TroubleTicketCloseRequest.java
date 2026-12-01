package jan.jan.trouble_ticket_service.model;

import jan.jan.trouble_ticket_service.enums.TroubleTicketCloseStatus;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TroubleTicketCloseRequest implements Serializable {

    private TroubleTicketCloseStatus status;

}
