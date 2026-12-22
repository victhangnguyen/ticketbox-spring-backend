// Path: src/main/java/com/ticketbox/springcoredemo/exception/FeaturedEventNotFoundException.java
// (chuyển từ package rest sang package exception: kéo thả tệp trong Explorer, chọn cập nhật import khi được hỏi)
package com.ticketbox.springcoredemo.exception;

// C04L06-01: Chuyển Handler Từ FeaturedEventRestController Sang @ControllerAdvice

// Ngoại lệ tùy chỉnh: kế thừa RuntimeException (unchecked) nên không phải khai báo throws
public class FeaturedEventNotFoundException extends RuntimeException {

  public FeaturedEventNotFoundException(String message) {
    super(message);
  }
}
