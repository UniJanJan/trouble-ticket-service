package jan.jan.trouble_ticket_service.controller.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jan.jan.trouble_ticket_service.controller.token.JwtAuthenticationToken;
import jan.jan.trouble_ticket_service.model.JwtClaims;
import jan.jan.trouble_ticket_service.provider.TenantIdProvider;
import jan.jan.trouble_ticket_service.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Optional;


@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {

    private static final String AUTHORIZATION_HEADER_NAME = "Authorization";
    private static final String BEARER_TOKEN_PREFIX = "Bearer ";

    private final JwtService jwtService;
    private final TenantIdProvider tenantIdProvider;

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        return request.getServletPath().startsWith("/api/v1/jwt");
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        try {
            authenticateAndSetTenantId(request);
            filterChain.doFilter(request, response);
        } finally {
            tenantIdProvider.resetTenantId();
        }

    }

    private void authenticateAndSetTenantId(HttpServletRequest request) {
        parseJwt(request)
                .map(jwtService::getClaims)
                .ifPresent(this::authenticateAndSetTenantId);
    }

    private void authenticateAndSetTenantId(JwtClaims claims) {
        tenantIdProvider.setTenantId(claims.getTenantId());
        setUpAuthentication(claims);
    }

    private void setUpAuthentication(JwtClaims claims) {
        SecurityContext context = SecurityContextHolder.createEmptyContext();
        Authentication authToken = createAuthenticationToken(claims);
        context.setAuthentication(authToken);
        SecurityContextHolder.setContext(context);
    }

    private Optional<String> parseJwt(HttpServletRequest request) {
        return Optional.ofNullable(request.getHeader(AUTHORIZATION_HEADER_NAME))
                .filter(header -> header.startsWith(BEARER_TOKEN_PREFIX))
                .map(header -> header.substring(BEARER_TOKEN_PREFIX.length()));
    }

    private Authentication createAuthenticationToken(JwtClaims validatedClaims) {
        return JwtAuthenticationToken.builder()
                .jwt(validatedClaims.getSourceJwt())
                .roles(validatedClaims.getRoles())
                .isAuthenticated(true)
                .build();
    }

}
