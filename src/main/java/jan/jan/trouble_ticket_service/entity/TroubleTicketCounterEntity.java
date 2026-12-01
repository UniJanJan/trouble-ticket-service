package jan.jan.trouble_ticket_service.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "trouble_ticket_counter")
public class TroubleTicketCounterEntity {

    @EmbeddedId
    private Id id;

    @Column(name = "value")
    private Integer value;

    @Embeddable
    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Id {

        @Column(name = "tenant_id")
        private String tenantId;

        @Column(name = "year")
        private Integer year;

        public static Id of(String tenantId, Integer year) {
            return new Id(tenantId, year);
        }

    }

    public Integer incrementAndGet() {
        return ++this.value;
    }

}
