package jan.jan.trouble_ticket_service.controller.advice;

import jan.jan.trouble_ticket_service.exception.TroubleTicketServiceException;
import jan.jan.trouble_ticket_service.model.Error;
import jan.jan.trouble_ticket_service.properties.ErrorProperties;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import tools.jackson.databind.exc.InvalidFormatException;

import java.util.stream.Collectors;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

    private final ErrorProperties errorProperties;

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Error> handleException(MethodArgumentNotValidException exception) {
        System.out.println(exception); // TODO
        return ResponseEntity.badRequest()
                .body(Error.builder()
                        .code("VALIDATION_ERROR")
                        .message(exception.getBindingResult().getFieldErrors().stream()
                                .map(DefaultMessageSourceResolvable::getDefaultMessage)
                                .collect(Collectors.joining(StringUtils.SPACE)))
                        .requestId("TODO") //TODO
                .build());
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Error> handleException(HttpMessageNotReadableException exception) {
        if (exception.getCause() instanceof InvalidFormatException cause
                && cause.getTargetType().isEnum()) {
            return ResponseEntity.badRequest()
                    .body(Error.builder()
                            .code("VALIDATION_ERROR")
                            .message(String.format("Pole '%s' ma niedozwoloną wartość dla tej operacji.",
                                    cause.getPath().getLast().getPropertyName()))
                            .requestId("TODO") //TODO
                            .build());
        } else {
            return ResponseEntity.badRequest()
                    .body(Error.builder()
                            .code("MESSAGE_NOT_READABLE")
                            .message(exception.getMessage())
                            .requestId("TODO") //TODO
                            .build());
        }
    }

    @ExceptionHandler(TroubleTicketServiceException.class)
    public ResponseEntity<Error> handleException(TroubleTicketServiceException exception) {

        var property = errorProperties.properties().get(exception.getType().name());

        return ResponseEntity
                    .status(property.status())
                    .body(Error.builder()
                            .code(exception.getType().name())
                            .message(String.format(property.message(), exception.getParams()))
                            .requestId("TODO")
                            .build());

    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Error> handleException(Exception exception) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Error.builder()
                        .code("UNKNOWN_ERROR")
                        .message(exception.getMessage())
                        .requestId("TODO")
                        .build());
    }

}
