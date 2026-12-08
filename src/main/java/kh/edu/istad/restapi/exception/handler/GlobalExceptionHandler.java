package kh.edu.istad.restapi.exception.handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

//Step1. Mark annotation @RestControllerAvice
@RestControllerAdvice
public class GlobalExceptionHandler {

    // Ste 2 . Create exception handler method

        @ExceptionHandler(ResponseStatusException.class)
//                @ResponseStatus(HttpStatus.BAD_REQUEST)
        public ResponseEntity<ProblemDetail> handler(ResponseStatusException exception){

            // Create abject of ProblemDetail
            ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
                    exception.getStatusCode(),
                     exception.getReason()
            );
        return  ResponseEntity.status(exception.getStatusCode()).body(problemDetail);
    }
}
