package jan.jan.trouble_ticket_service.model;

import lombok.*;

import java.io.Serializable;
import java.time.ZonedDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Note implements Serializable {

    private String canonicalId;
    private String text;
    private ZonedDateTime creationDate;

}
