package jan.jan.trouble_ticket_service.model;

import jan.jan.trouble_ticket_service.enums.TroubleTicketStatus;
import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TroubleTicketSummary implements Serializable {

    private String externalId;
    private Long serviceId;
    private String description;
    private TroubleTicketStatus status;

}
