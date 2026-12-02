package jan.jan.trouble_ticket_service.enums;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;

public enum SecurityRole implements GrantedAuthority {
    READ, WRITE;

    @Override
    public @Nullable String getAuthority() {
        return this.name();
    }
}
