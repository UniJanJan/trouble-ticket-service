package jan.jan.trouble_ticket_service.model;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NoteCreateRequest implements Serializable {

    @NotBlank
    private String text;

}
