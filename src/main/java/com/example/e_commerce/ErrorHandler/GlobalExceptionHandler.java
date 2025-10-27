package com.example.e_commerce.ErrorHandler;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(InsufficientStockException.class)
    private ResponseEntity<ApiError> insufficientStockException(
            InsufficientStockException insufficientStockException, HttpServletRequest request
    ){
        ApiError apiError =
                new ApiError(
                  false,
                  406,
                        insufficientStockException.getMessage(),
                        request.getPathInfo(),
                        LocalDateTime.now()
                );
        return ResponseEntity.status(apiError.getStatus()).body(apiError);
    }

    @ExceptionHandler(ProductNotFound.class)
    private ResponseEntity<ApiError> productNotFound(ProductNotFound productNotFound,
                                                     HttpServletRequest request){
        ApiError apiError =
                new ApiError(
                  false,
                  404 ,
                        productNotFound.getMessage(),
                        request.getServletPath(),
                        LocalDateTime.now()
                );
        return ResponseEntity.status(apiError.getStatus()).body(apiError);
    }

    @ExceptionHandler(UserNotFoundException.class)
    private ResponseEntity<ApiError> userNotFoundException(UserNotFoundException userNotFoundException,
                                                           HttpServletRequest request){
        ApiError apiError =
                new ApiError(
                  false,
                  404,
                  userNotFoundException.getMessage(),
                  request.getServletPath(),
                  LocalDateTime.now()
                );
        return ResponseEntity.status(apiError.getStatus()).body(apiError);
    }

    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<?> orderNotFoundException(OrderNotFoundException orderNotFoundException,
                                                    HttpServletRequest request){
        ApiError apiError =
                new ApiError(
                        false,
                        404,
                        orderNotFoundException.getMessage(),
                        request.getServletPath(),
                        LocalDateTime.now()
                );
        return ResponseEntity.status(apiError.getStatus()).body(apiError);
    }

    @ExceptionHandler(NoCartAvailableException.class)
    public ResponseEntity<?> noCartAvailable(NoCartAvailableException noCartAvailableException,
                                                    HttpServletRequest request){
        ApiError apiError =
                new ApiError(
                        false,
                        404,
                        noCartAvailableException.getMessage(),
                        request.getServletPath(),
                        LocalDateTime.now()
                );
        return ResponseEntity.status(apiError.getStatus()).body(apiError);
    }

    @ExceptionHandler(CartItemNotFoundException.class)
    public ResponseEntity<?> cartItemNotFound(CartItemNotFoundException cartItemNotFoundException,
                                             HttpServletRequest request){
        ApiError apiError =
                new ApiError(
                        false,
                        404,
                        cartItemNotFoundException.getMessage(),
                        request.getServletPath(),
                        LocalDateTime.now()
                );
        return ResponseEntity.status(apiError.getStatus()).body(apiError);
    }
}
