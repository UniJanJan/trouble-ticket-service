package jan.jan.trouble_ticket_service.model;

import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NoteCreateRequest implements Serializable {

    private String text;

}
