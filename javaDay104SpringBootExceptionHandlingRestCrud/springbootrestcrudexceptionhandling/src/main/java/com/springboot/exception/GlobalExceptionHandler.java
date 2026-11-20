package com.springboot.exception;

import com.springboot.dto.ErrorMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.Date;

@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    //matching the "ProductNotFoundException.class" with in productService.java at getProduct() with throw new ProductNotFoundException("Product is Not Found");
    @ExceptionHandler(exception = ProductNotFoundException.class)
    public ResponseEntity handleProductNotFoundException(ProductNotFoundException ex)
     {
         //customizing our own error message
         ErrorMessage message = new ErrorMessage(ex.getMessage(), new Date(), HttpStatus.NOT_FOUND.name());
         log.error("I am in product Not Found Exception ");
         //sending it to the postman or any other tool  with status code of our own
         return new ResponseEntity<>(message,HttpStatus.NOT_FOUND);
     }

    @ExceptionHandler(exception = RuntimeException.class)
    public ResponseEntity handleRunTimeException(RuntimeException ex)
    {
        //customizing our own error message
        ErrorMessage message = new ErrorMessage(ex.getMessage(), new Date(), HttpStatus.INTERNAL_SERVER_ERROR.name());
        log.error("I am in Run time Exception ");
        //sending it to the postman or any other tool  with status code of our own
        return new ResponseEntity<>(message,HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(exception = Exception.class)
    public ResponseEntity handleException(Exception ex)
    {
        //customizing our own error message
        ErrorMessage message = new ErrorMessage(ex.getMessage(), new Date(), HttpStatus.INTERNAL_SERVER_ERROR.name());
        log.error("i am in Exception");
        //sending it to the postman or any other tool  with status code of our own
        return new ResponseEntity<>(message,HttpStatus.INTERNAL_SERVER_ERROR);
    }
    @ExceptionHandler(exception = ArrayIndexOutOfBoundsException.class)
    public ResponseEntity handleArrayIndexOutOfBoundException(ArrayIndexOutOfBoundsException ex)
    {
        //customizing our own error message
        ErrorMessage message = new ErrorMessage(ex.getMessage(), new Date(), HttpStatus.BAD_REQUEST.name());
        log.error("i am in array indexoutofbounds exception");
        //sending it to the postman or any other tool  with status code of our own
        return new ResponseEntity<>(message,HttpStatus.BAD_REQUEST);
    }
}
