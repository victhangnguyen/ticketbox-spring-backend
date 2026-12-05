// Path: src/main/java/com/ticketbox/springcoredemo/dto/FeaturedEvent.java
package com.ticketbox.springcoredemo.dto;

// C04L03-01: Danh Sách Sự Kiện Nổi Bật — Từ List<FeaturedEvent> Thành Mảng JSON
// POJO (DTO): lớp Java thông thường dùng để mang dữ liệu qua API
public class FeaturedEvent {

  // Các field private: Jackson KHÔNG đọc trực tiếp, chỉ gọi getter/setter
  private String eventName;
  private String organizerName;
  private int ticketPrice;

  // Constructor không tham số: để Jackson tạo object rỗng rồi gọi setter khi đọc
  // JSON
  public FeaturedEvent() {
  }

  // Constructor đầy đủ: tiện lợi để tạo nhanh dữ liệu mẫu
  public FeaturedEvent(String eventName, String organizerName, int ticketPrice) {
    this.eventName = eventName;
    this.organizerName = organizerName;
    this.ticketPrice = ticketPrice;
  }

  // Getter: Jackson gọi khi chuyển POJO thành JSON (getEventName -> "eventName")
  public String getEventName() {
    return eventName;
  }

  // Setter: Jackson gọi khi chuyển JSON thành POJO ("eventName" -> setEventName)
  public void setEventName(String eventName) {
    this.eventName = eventName;
  }

  public String getOrganizerName() {
    return organizerName;
  }

  public void setOrganizerName(String organizerName) {
    this.organizerName = organizerName;
  }

  public int getTicketPrice() {
    return ticketPrice;
  }

  public void setTicketPrice(int ticketPrice) {
    this.ticketPrice = ticketPrice;
  }

  // C04L03-02: Ví Dụ 2: Getter Quyết Định Thuộc Tính JSON — isFree(), Getter Tính
  // Toán Và Field Thiếu Getter

  // Field KHÔNG có getter/setter: Jackson bỏ qua hoàn toàn, không xuất hiện trong
  // JSON
  private String internalNote = "Chi dung noi bo";

  // Getter tính toán (không có field tương ứng) vẫn tạo ra thuộc tính JSON.
  // Với boolean, tiền tố "is" bị bỏ đi: isFree() -> thuộc tính "free" (KHÔNG phải
  // "isFree")
  public boolean isFree() {
    return ticketPrice == 0;
  }

  // Getter tính toán trả về chuỗi: getPriceText() -> thuộc tính "priceText"
  public String getPriceText() {
    return ticketPrice == 0 ? "Mien phi" : ticketPrice + " VND";
  }
}
