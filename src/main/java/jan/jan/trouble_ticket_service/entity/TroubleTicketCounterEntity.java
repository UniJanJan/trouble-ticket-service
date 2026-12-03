package jan.jan.trouble_ticket_service.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.TenantId;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "trouble_ticket_counter")
public class TroubleTicketCounterEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @TenantId
    @Column(name = "tenant_id")
    private String tenantId;

    @Column(name = "year")
    private Integer year;

    @Column(name = "value")
    private Integer value;

    public Integer incrementAndGet() {
        return ++this.value;
    }

}
