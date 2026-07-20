package com.example.library.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

/**
 * ✅ Custom Validation Annotation — kiểm tra bookId có THỰC SỰ TỒN TẠI
 * trong Database hay không, ngay tại tầng validate (@Valid), TRƯỚC KHI
 * request đi vào Controller/Service.
 *
 * Khác biệt quan trọng so với các Custom Annotation trước đó (VD: @ValidPoster
 * ở project moviealbum): annotation này cần TRUY VẤN DATABASE để kiểm tra,
 * nên BookIdValidator bên dưới cần được Spring quản lý (inject BookRepository).
 */
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = BookIdValidator.class)
@Documented
public @interface ExistingBookId {

    String message() default "Sách không tồn tại trong hệ thống";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
