// Path: src/main/java/com/ticketbox/springcoredemo/exception/GlobalRestExceptionHandler.java
package com.ticketbox.springcoredemo.exception;

import com.ticketbox.springcoredemo.dto.ApiErrorResponse;
import java.time.Instant;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

// C04L06-01: Chuyển Handler Từ FeaturedEventRestController Sang @ControllerAdvice

// @ControllerAdvice: các @ExceptionHandler bên trong áp dụng cho MỌI Controller của ứng dụng
@ControllerAdvice
public class GlobalRestExceptionHandler {

  // Không tìm thấy sự kiện nổi bật -> 404 (mã giữ nguyên từ Lesson 05, chỉ đổi chỗ)
  @ExceptionHandler
  public ResponseEntity<ApiErrorResponse> handleNotFound(
    FeaturedEventNotFoundException exc
  ) {
    return buildResponse(HttpStatus.NOT_FOUND, exc.getMessage());
  }

  // Giá trị path variable sai kiểu (ví dụ "abc" cho int) -> 400
  @ExceptionHandler
  public ResponseEntity<ApiErrorResponse> handleTypeMismatch(
    MethodArgumentTypeMismatchException exc
  ) {
    String message =
      "Gia tri '" +
      exc.getValue() +
      "' cua tham so '" +
      exc.getName() +
      "' khong hop le";
    return buildResponse(HttpStatus.BAD_REQUEST, message);
  }

  // JSON gửi lên sai cú pháp hoặc sai kiểu dữ liệu -> 400
  @ExceptionHandler
  public ResponseEntity<ApiErrorResponse> handleUnreadableBody(
    HttpMessageNotReadableException exc
  ) {
    return buildResponse(
      HttpStatus.BAD_REQUEST,
      "Noi dung JSON gui len khong hop le"
    );
  }

  // Phương thức tiện ích: dựng ResponseEntity lỗi để các handler không lặp lại code
  private ResponseEntity<ApiErrorResponse> buildResponse(
    HttpStatus status,
    String message
  ) {
    ApiErrorResponse error = new ApiErrorResponse(
      status.value(),
      message,
      Instant.now()
    );
    return new ResponseEntity<>(error, status);
  }

  // C04L06-02: EventController (Làm Việc Với Database) Dùng Chung Handler Toàn Cục

  // Không tìm thấy sự kiện trong database -> 404, dùng chung phương thức buildResponse
  @ExceptionHandler
  public ResponseEntity<ApiErrorResponse> handleEventNotFound(
    EventNotFoundException exc
  ) {
    return buildResponse(HttpStatus.NOT_FOUND, exc.getMessage());
  }
}
