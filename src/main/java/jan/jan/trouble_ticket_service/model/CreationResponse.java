package jan.jan.trouble_ticket_service.model;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor(staticName = "from", access = AccessLevel.PRIVATE)
public class CreationResponse<T> {

    private final T body;
    private final boolean alreadyCreated;

    public static <T> CreationResponse<T> alreadyCreated(T body) {
        return CreationResponse.from(body, true);
    }

    public static <T> CreationResponse<T> newlyCreated(T body) {
        return CreationResponse.from(body, false);
    }

}
