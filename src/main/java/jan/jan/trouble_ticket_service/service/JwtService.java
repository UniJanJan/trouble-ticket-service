package jan.jan.trouble_ticket_service.service;

import jan.jan.trouble_ticket_service.model.JwtClaims;

public interface JwtService {

    String generateJwt(JwtClaims claims);

    JwtClaims getClaims(String jwt);

}
