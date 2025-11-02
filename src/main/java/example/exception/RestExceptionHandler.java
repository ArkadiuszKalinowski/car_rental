package example.exception;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class RestExceptionHandler extends ResponseEntityExceptionHandler {
    @ExceptionHandler( { CarTypeNotAvailableException.class })
    protected ResponseEntity<Object> handleCarNotFound(
        Exception exception, WebRequest request) {
        return handleExceptionInternal(exception, "Car type is not available for given time period", new HttpHeaders(), HttpStatus.NOT_FOUND, request);
    }

    @ExceptionHandler({
        InvalidNumberOfDaysException.class
    })
    protected ResponseEntity<Object> handleBadRequest(
        Exception exception, WebRequest request) {
        return handleExceptionInternal(exception, "Number of days must be greater than zero", new HttpHeaders(), HttpStatus.BAD_REQUEST, request);
    }

}
