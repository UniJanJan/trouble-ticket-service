package jan.jan.trouble_ticket_service.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jan.jan.trouble_ticket_service.enums.TroubleTicketCreateStatus;
import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TroubleTicketCreateRequest implements Serializable {

    @NotBlank
    private String externalId;

    @NotNull
    @Positive
    private Long serviceId;

    @NotBlank
    private String description;

    @NotNull
    private TroubleTicketCreateStatus status;

    @NotBlank
    private String note;

}
