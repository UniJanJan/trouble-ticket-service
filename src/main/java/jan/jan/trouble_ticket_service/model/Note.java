package jan.jan.trouble_ticket_service.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.io.Serializable;
import java.time.ZonedDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Note implements Serializable {

    @NotBlank
    @JsonProperty("id")
    private String canonicalId;

    @NotBlank
    private String text;

    @NotNull
    @JsonProperty("date")
    private ZonedDateTime creationDate;

}
