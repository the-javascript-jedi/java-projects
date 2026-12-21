package com.ecommerce.sb_ecom.exceptions;

import com.ecommerce.sb_ecom.payload.APIResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

/**
 * Global exception handler for all REST controllers.
 * <p>
 * @RestControllerAdvice makes Spring apply the @ExceptionHandler methods below to
 * every @RestController in the app, and serializes the return value as JSON.
 * (Similar in spirit to a global error middleware in Express.)
 */
@RestControllerAdvice
public class MyGlobalExceptionHandler {

    /**
     * Handles validation failures raised when a request body annotated with @Valid
     * breaks a constraint (e.g. @NotBlank, @Size on the model fields).
     *
     * @param e the exception holding all validation errors
     * @return a JSON map of {fieldName: errorMessage} with HTTP 400 Bad Request
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> myMethodArgumentNotValidException(MethodArgumentNotValidException e){
        // Map that will become the JSON response body, e.g. {"categoryName": "must not be blank"}
        Map<String,String> response=new HashMap<String,String>();

        // Loop over every validation error collected during binding
        e.getBindingResult().getAllErrors().forEach(err->{
            // Cast to FieldError to get the name of the field that failed validation
            String fieldName=((FieldError)err).getField();
            // The message defined in the constraint annotation (or Spring's default)
            String message=err.getDefaultMessage();
            response.put(fieldName,message);
        });

        // Send the field-to-message map back to the client with a 400 status
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    /**
     * Handles ResourceNotFoundException thrown from any service/controller
     * (e.g. when a category id doesn't exist on update or delete).
     *
     * @param e the exception that was thrown; Spring passes the same object in here
     * @return the error message as plain text with HTTP 404 Not Found
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<APIResponse> myResourceNotFoundException(ResourceNotFoundException e){
        // The text passed to super(...) in the exception's constructor,
        // e.g. "Category not found with categoryId: 5"
        String message=e.getMessage();
        APIResponse apiResponse=new APIResponse(message,false);
        // Send that message back to the client with a 404 status
        return new ResponseEntity<>(apiResponse,HttpStatus.NOT_FOUND);

    }


    @ExceptionHandler(APIException.class)
    public ResponseEntity<APIResponse> ApiException(APIException  e){
        // The text passed to super(...) in the exception's constructor,
        // e.g. "Category not found with categoryId: 5"
        String message=e.getMessage();
        APIResponse apiResponse=new APIResponse(message,false);
        // Send that message back to the client with a 404 status
        return new ResponseEntity<>(apiResponse,HttpStatus.BAD_REQUEST);

    }
}
