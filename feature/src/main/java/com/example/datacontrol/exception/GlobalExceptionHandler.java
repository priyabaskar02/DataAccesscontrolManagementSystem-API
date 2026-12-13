package com.example.datacontrol.exception;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;
@RestControllerAdvice
public class GlobalExceptionHandler {
 @ExceptionHandler(ResourceNotFoundException.class) public ResponseEntity<?> notFound(RuntimeException ex){return error(HttpStatus.NOT_FOUND,ex.getMessage());}
 @ExceptionHandler(ConflictException.class) public ResponseEntity<?> conflict(RuntimeException ex){return error(HttpStatus.CONFLICT,ex.getMessage());}
 @ExceptionHandler(ForbiddenException.class) public ResponseEntity<?> forbidden(RuntimeException ex){return error(HttpStatus.FORBIDDEN,ex.getMessage());}
 @ExceptionHandler(IllegalArgumentException.class) public ResponseEntity<?> badRequest(RuntimeException ex){return error(HttpStatus.BAD_REQUEST,ex.getMessage());}
 @ExceptionHandler(MethodArgumentNotValidException.class) public ResponseEntity<?> validation(MethodArgumentNotValidException ex){Map<String,String> fields=new LinkedHashMap<>();for(FieldError e:ex.getBindingResult().getFieldErrors())fields.put(e.getField(),e.getDefaultMessage());Map<String,Object> body=new LinkedHashMap<>();body.put("timestamp",Instant.now());body.put("status",400);body.put("error","Validation failed");body.put("fields",fields);return ResponseEntity.badRequest().body(body);}
 private ResponseEntity<Map<String,Object>> error(HttpStatus status,String message){Map<String,Object> body=new LinkedHashMap<>();body.put("timestamp",Instant.now());body.put("status",status.value());body.put("error",message);return ResponseEntity.status(status).body(body);}
}
