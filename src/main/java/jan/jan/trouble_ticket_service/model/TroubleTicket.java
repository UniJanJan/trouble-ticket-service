package jan.jan.trouble_ticket_service.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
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

    @NotBlank
    @JsonProperty("id")
    private String canonicalId;

    @NotBlank
    private String externalId;

    @NotNull
    @Positive
    private Long serviceId;

    @NotBlank
    private String description;

    @NotNull
    private TroubleTicketStatus status;

    @NotNull
    private List<Note> notes;

}
