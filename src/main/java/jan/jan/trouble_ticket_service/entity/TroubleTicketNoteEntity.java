package jan.jan.trouble_ticket_service.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.ZonedDateTime;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "trouble_ticket_note")
public class TroubleTicketNoteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "trouble_ticket_id", referencedColumnName = "id")
    private TroubleTicketEntity troubleTicket;

    @Column(name = "canonical_id")
    private String canonicalId;

    @Column(name = "text")
    private String text;

    @Column(name = "creation_timestamp")
    private ZonedDateTime creationTimestamp; // TODO

}
