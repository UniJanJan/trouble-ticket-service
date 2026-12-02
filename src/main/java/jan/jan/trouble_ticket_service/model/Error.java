package jan.jan.trouble_ticket_service.model;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Error {

    @NotBlank
    private String code;

    @NotBlank
    private String message;

    @NotBlank
    private String requestId;

}
