package pk.edu.sibau.governmentappointment.controller;
import org.springframework.http.*;import org.springframework.security.access.AccessDeniedException;import org.springframework.web.bind.MethodArgumentNotValidException;import org.springframework.web.bind.annotation.*;import java.util.*;
@RestControllerAdvice public class ApiExceptionHandler {
@ExceptionHandler(IllegalArgumentException.class) ResponseEntity<?> badRequest(IllegalArgumentException e){return ResponseEntity.badRequest().body(Map.of("message",e.getMessage()));}
@ExceptionHandler(MethodArgumentNotValidException.class) ResponseEntity<?> validation(MethodArgumentNotValidException e){String m=e.getBindingResult().getFieldErrors().stream().findFirst().map(x->x.getField()+" "+x.getDefaultMessage()).orElse("Invalid request");return ResponseEntity.badRequest().body(Map.of("message",m));}
@ExceptionHandler(NoSuchElementException.class) ResponseEntity<?> notFound(){return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message","The requested resource was not found"));}
@ExceptionHandler(AccessDeniedException.class) ResponseEntity<?> denied(){return ResponseEntity.status(403).body(Map.of("message","You do not have permission to perform this action"));}
@ExceptionHandler(Exception.class) ResponseEntity<?> failure(Exception e){return ResponseEntity.status(500).body(Map.of("message","The request could not be completed"));}
}
