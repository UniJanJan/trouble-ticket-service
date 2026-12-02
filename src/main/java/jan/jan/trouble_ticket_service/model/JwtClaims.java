package jan.jan.trouble_ticket_service.model;

import lombok.*;
import org.springframework.security.core.GrantedAuthority;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JwtClaims {

    private String sourceJwt;
    private String tenantId;
    private List<GrantedAuthority> roles;

}
