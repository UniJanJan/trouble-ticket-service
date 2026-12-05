package jan.jan.trouble_ticket_service.service;

import jan.jan.trouble_ticket_service.model.JwtClaims;

import java.util.Optional;

public interface JwtService {

    String generateJwt(JwtClaims claims);

    Optional<JwtClaims> getClaims(String jwt);

}
