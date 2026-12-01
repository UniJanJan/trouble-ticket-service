package jan.jan.trouble_ticket_service.model;

import jan.jan.trouble_ticket_service.enums.TroubleTicketStatus;
import lombok.*;

import java.io.Serializable;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TroubleTicket implements Serializable {

    private String canonicalId;
    private String externalId;
    private Long serviceId;
    private String description;
    private TroubleTicketStatus status;
    private List<Note> notes;

}
