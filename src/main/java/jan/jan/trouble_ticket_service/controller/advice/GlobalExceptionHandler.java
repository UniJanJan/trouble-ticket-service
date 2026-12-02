package jan.jan.trouble_ticket_service.controller.advice;

import jan.jan.trouble_ticket_service.model.Error;
import org.apache.commons.lang3.StringUtils;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import tools.jackson.databind.exc.InvalidFormatException;

import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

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

}
