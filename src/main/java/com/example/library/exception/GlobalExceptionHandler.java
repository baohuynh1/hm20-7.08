package com.example.library.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

/**
 * ✅ @RestControllerAdvice = @ControllerAdvice + @ResponseBody kết hợp sẵn.
 * Bắt lỗi tập trung tại một nơi cho TOÀN BỘ Controller trong ứng dụng,
 * thay vì để lộ stack trace/Whitelabel Error Page mặc định xấu xí của Spring Boot.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Không tìm thấy Book theo id -> HTTP 404.
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFound(ResourceNotFoundException e) {
        ErrorResponse error = new ErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                e.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    /**
     * Lỗi validate (@Valid thất bại, VD từ BookUpdateStockDTO/BookCreateDTO) -> HTTP 400.
     * Gộp toàn bộ message lỗi của các field lại thành 1 chuỗi dễ đọc.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationErrors(MethodArgumentNotValidException e) {
        String message = e.getBindingResult().getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining("; "));

        ErrorResponse error = new ErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                message,
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }
}
