// Path: src/main/java/com/ticketbox/springcoredemo/exception/EventNotFoundException.java
package com.ticketbox.springcoredemo.exception;

// C04L06-02: EventController (Làm Việc Với Database) Dùng Chung Handler Toàn Cục

// Ngoại lệ cho sự kiện trong database: không tìm thấy bản ghi với khóa chính đã cho
public class EventNotFoundException extends RuntimeException {

  public EventNotFoundException(String message) {
    super(message);
  }
}
