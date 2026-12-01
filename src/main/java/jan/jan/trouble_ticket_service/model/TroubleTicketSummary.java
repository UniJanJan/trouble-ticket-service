package jan.jan.trouble_ticket_service.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jan.jan.trouble_ticket_service.enums.TroubleTicketStatus;
import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TroubleTicketSummary implements Serializable {

    @NotBlank
    private String externalId;

    @NotNull
    @Positive
    private Long serviceId;

    @NotBlank
    private String description;

    @NotNull
    private TroubleTicketStatus status;

}
