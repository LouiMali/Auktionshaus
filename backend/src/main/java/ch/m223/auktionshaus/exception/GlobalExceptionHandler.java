package ch.m223.auktionshaus.exception;

import ch.m223.auktionshaus.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ItemNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleItemNotFound(ItemNotFoundException exception) {
        return new ErrorResponse(404, exception.getMessage(), Map.of());
    }

    @ExceptionHandler(AuctionNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleAuctionNotFound(AuctionNotFoundException exception) {
        return new ErrorResponse(404, exception.getMessage(), Map.of());
    }

    @ExceptionHandler(ItemInUseException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleItemInUse(ItemInUseException exception) {
        return new ErrorResponse(409, exception.getMessage(), Map.of());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleValidation(MethodArgumentNotValidException exception) {
        Map<String, String> errors = new HashMap<>();
        for (FieldError error : exception.getBindingResult().getFieldErrors()) {
            errors.put(error.getField(), error.getDefaultMessage());
        }
        return new ErrorResponse(400, "Die Eingaben sind ungültig.", errors);
    }

    @ExceptionHandler(InvalidInputException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleInvalidInput(InvalidInputException exception) {
        return new ErrorResponse(400, "Die Eingaben sind ungültig.",
                Map.of(exception.getField(), exception.getMessage()));
    }

    @ExceptionHandler(UsernameTakenException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleUsernameTaken(UsernameTakenException exception) {
        return new ErrorResponse(409, exception.getMessage(), Map.of());
    }
}
