package br.com.hendersonkleber.api_cidades.exception;

import br.com.hendersonkleber.api_cidades.dto.ExceptionDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;
import java.util.List;

@RestControllerAdvice
public class GlobalHandlerException {
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionDTO> handleException(Exception exception, WebRequest request) {
        var status = HttpStatus.INTERNAL_SERVER_ERROR;

        var response = new ExceptionDTO(
                LocalDateTime.now(),
                request.getDescription(false).replace("uri=", ""),
                status.value(),
                status.getReasonPhrase(),
                List.of(exception.getMessage())
        );

        return ResponseEntity.status(status).body(response);
    }
}
