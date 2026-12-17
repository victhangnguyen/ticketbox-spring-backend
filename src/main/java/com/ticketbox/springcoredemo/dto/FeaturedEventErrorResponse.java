// Path: src/main/java/com/ticketbox/springcoredemo/dto/FeaturedEventErrorResponse.java
package com.ticketbox.springcoredemo.dto;

import java.time.Instant;


// C04L05-01: Lớp Phản Hồi Lỗi, Ngoại Lệ Tùy Chỉnh Và Ném Ngoại Lệ — Nhưng Chưa Có Handler

// POJO mô tả phản hồi lỗi gửi về client; Jackson sẽ đổi thành JSON qua các getter
public class FeaturedEventErrorResponse {

  private int status; // mã trạng thái HTTP, ví dụ 404
  private String message; // thông điệp mô tả lỗi
  private Instant timestamp; // thời điểm xảy ra lỗi

  // Constructor không tham số: giữ theo chuẩn POJO
  public FeaturedEventErrorResponse() {
  }

  public FeaturedEventErrorResponse(int status, String message, Instant timestamp) {
    this.status = status;
    this.message = message;
    this.timestamp = timestamp;
  }

  public int getStatus() {
    return status;
  }

  public void setStatus(int status) {
    this.status = status;
  }

  public String getMessage() {
    return message;
  }

  public void setMessage(String message) {
    this.message = message;
  }

  public Instant getTimestamp() {
    return timestamp;
  }

  public void setTimestamp(Instant timestamp) {
    this.timestamp = timestamp;
  }
}
