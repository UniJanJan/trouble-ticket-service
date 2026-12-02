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

    @NotBlank(message = "Pole 'externalId' nie może być puste.")
    private String externalId;

    @NotNull(message = "Pole 'serviceId' musi mieć wartość.")
    @Positive(message = "Wartość pola 'serviceId' musi być dodatnia.")
    private Long serviceId;

    @NotBlank(message = "Pole 'description' nie może być puste.")
    private String description;

    @NotNull(message = "Pole 'status' musi mieć wartość.")
    private TroubleTicketCreateStatus status;

    @NotBlank(message = "Pole 'note' nie może być puste.")
    private String note;

}
