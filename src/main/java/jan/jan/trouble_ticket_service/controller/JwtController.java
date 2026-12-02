package jan.jan.trouble_ticket_service.controller;

import jan.jan.trouble_ticket_service.enums.SecurityRole;
import jan.jan.trouble_ticket_service.model.JwtClaims;
import jan.jan.trouble_ticket_service.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/jwt")
@RequiredArgsConstructor
public class JwtController {

    private final JwtService jwtService;

    @GetMapping
    public String issueJwt(@RequestParam String tenantId) {
        return jwtService.generateJwt(JwtClaims.builder()
                .tenantId(tenantId)
                .roles(List.of(SecurityRole.READ, SecurityRole.WRITE)) // TODO
                .build());
    }

}
