package jan.jan.trouble_ticket_service.entity;


import jakarta.persistence.*;
import jan.jan.trouble_ticket_service.enums.TroubleTicketStatus;
import lombok.*;
import org.hibernate.annotations.TenantId;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "trouble_ticket")
public class TroubleTicketEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    
    @Version
    @Column(name = "version")
    private Long version;

    @TenantId
    @Column(name = "tenant_id")
    private String tenantId;

    @Column(name = "canonical_id")
    private String canonicalId;

    @Column(name = "external_id")
    private String externalId;

    @Column(name = "service_id")
    private Long serviceId;

    @Column(name = "description")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private TroubleTicketStatus status;

    @OneToMany(mappedBy = "troubleTicket", cascade = CascadeType.PERSIST)
    private List<TroubleTicketNoteEntity> notes;

    @Column(name = "notes_counter")
    private Integer notesCounter;

    public Integer incrementAndGetNotesCounter() {
        if (Objects.isNull(this.notesCounter))
            this.notesCounter = 0;
        return ++this.notesCounter;
    }

    public void addNote(TroubleTicketNoteEntity note) {
        if (Objects.isNull(this.notes))
            this.notes = new ArrayList<>();
        this.notes.add(note);
        note.setTroubleTicket(this);
    }

}
