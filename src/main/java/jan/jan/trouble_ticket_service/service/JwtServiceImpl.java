package jan.jan.trouble_ticket_service.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import jan.jan.trouble_ticket_service.model.JwtClaims;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.ArrayList;
import java.util.Date;
import java.util.Optional;

@Service
class JwtServiceImpl implements JwtService {

    private static final String TENANT_ID_FIELD = "tenantId";
    private static final String ROLES_FIELD = "roles";

    private final String jwtSecret = "armavirumquecanotroiaequiprimusaborisitaliamfatoprofuguslaviniaquevenitlittora";
    private final Long jwtExpirationMs = 3000000L; /* 50 min */

    private SecretKey secretKey;
    private JwtParser jwtParser;

    @PostConstruct
    public void setUpSecretKey() {
        this.secretKey = this.getSigningKey();
        this.jwtParser = Jwts.parser().verifyWith(this.secretKey).build();
    }

    private SecretKey getSigningKey() {
        byte[] keyBytes = Decoders.BASE64.decode(this.jwtSecret);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String generateJwt(JwtClaims claims) {
        Date timestamp = new Date();
        return Jwts.builder()
                .claim(TENANT_ID_FIELD, claims.getTenantId())
                .claim(ROLES_FIELD, claims.getRoles())
                .subject(claims.getTenantId())
                .issuedAt(timestamp)
                .expiration(new Date(timestamp.getTime() + this.jwtExpirationMs))
                .signWith(this.secretKey)
                .compact();
    }

    @Override
    public Optional<JwtClaims> getClaims(String jwt) {
        try {
            Claims claims = this.jwtParser.parseSignedClaims(jwt).getPayload();
            return Optional.of(buildOwnClaims(jwt, claims));
        } catch (Exception e) {
            System.out.println("JWT parsing failure! " + e.getMessage());
            return Optional.empty();
        }
    }

    private JwtClaims buildOwnClaims(String jwt, Claims claims) {
        return JwtClaims.builder()
                .sourceJwt(jwt)
                .tenantId(claims.get(TENANT_ID_FIELD, String.class))
                .roles(claims.get(ROLES_FIELD, ArrayList.class))
                .build();
    }

}
