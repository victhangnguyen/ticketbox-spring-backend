// Path: src/main/java/com/ticketbox/springcoredemo/rest/FeaturedEventNotFoundException.java
package com.ticketbox.springcoredemo.rest;

// C04L05-01: Lớp Phản Hồi Lỗi, Ngoại Lệ Tùy Chỉnh Và Ném Ngoại Lệ — Nhưng Chưa Có Handler

// Ngoại lệ tùy chỉnh: kế thừa RuntimeException (unchecked) nên không phải khai báo throws
public class FeaturedEventNotFoundException extends RuntimeException {

  public FeaturedEventNotFoundException(String message) {
    super(message); // lưu thông điệp ở lớp cha để lấy lại bằng getMessage()
  }
}
