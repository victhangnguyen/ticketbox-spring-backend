// Path: src/main/java/com/ticketbox/springcoredemo/rest/FeaturedEventRestController.java (sau khi refactor)
package com.ticketbox.springcoredemo.rest;

import com.ticketbox.springcoredemo.dto.FeaturedEvent;
import com.ticketbox.springcoredemo.exception.FeaturedEventNotFoundException;
import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// C04L03-01: Danh Sách Sự Kiện Nổi Bật — Từ List<FeaturedEvent> Thành Mảng JSON
// C04L04-01: Refactor — Nạp Danh Sách Sự Kiện Nổi Bật Một Lần Bằng @PostConstruct
@RestController
@RequestMapping("/api") // Tiền tố chung: URL đầy đủ là /api/featured-events
public class FeaturedEventRestController {

  // Danh sách sự kiện nổi bật: khai báo là field để dùng chung cho mọi yêu cầu
  private List<FeaturedEvent> featuredEvents;

  // C04L04-01: Thay vì lặp đi lặp lại tác vụ này, thì dùng @PostConstruct để
  // loadData
  // @PostConstruct: Spring gọi đúng MỘT LẦN sau khi Bean được tạo xong
  @PostConstruct
  public void loadData() {
    featuredEvents = new ArrayList<>();
    featuredEvents.add(new FeaturedEvent("Music Festival 2026", "TicketBox Organizer", 500000));
    featuredEvents.add(new FeaturedEvent("Hoi Cho Sach 2026", "NXB Tre", 0));
    featuredEvents.add(new FeaturedEvent("Workshop Spring Boot", "Luv2code Academy", 300000));
    System.out.println("Da nap " + featuredEvents.size() + " su kien noi bat vao bo nho");
  }

  // Giờ chỉ cần trả về danh sách đã nạp sẵn
  @GetMapping("/featured-events")
  public List<FeaturedEvent> getFeaturedEvents() {
    return featuredEvents;
  }

  // Path variable kiểu int: eventId dùng làm chỉ số trong danh sách
  @GetMapping("/featured-events/{eventId}")
  // eventId dùng làm chỉ số trong danh sách (chỉ cho bài minh họa; bài sau dùng
  // khóa chính thật)
  // C04L05-01: Lớp Phản Hồi Lỗi, Ngoại Lệ Tùy Chỉnh Và Ném Ngoại Lệ — Nhưng Chưa
  // Có Handler
  public FeaturedEvent getFeaturedEvent(@PathVariable int eventId) {
    if (eventId < 0 || eventId >= featuredEvents.size()) {
      throw new FeaturedEventNotFoundException("Khong tim thay su kien noi bat co ma: " + eventId);
    }

    return featuredEvents.get(eventId);
  }

  // Path variable kiểu String: Spring tự giải mã %20 thành dấu cách.
  // Tên {organizerName} khớp với tên tham số organizerName nên không cần chỉ rõ
  // trong @PathVariable
  @GetMapping("/organizers/{organizerName}/featured-events")
  public List<FeaturedEvent> getFeaturedEventsByOrganizer(@PathVariable String organizerName) {
    System.out.println("organizerName: " + organizerName);
    return featuredEvents.stream()
        .filter(e -> e.getOrganizerName().equalsIgnoreCase(organizerName))
        .toList();
  }

  @PostMapping("/featured-events/preview")
  public FeaturedEvent preview(@RequestBody FeaturedEvent event) {
    return event;
  }

  // ===== Xử lý ngoại lệ: mỗi handler bắt MỘT loại ngoại lệ cụ thể =====
  // C04L05-02: @ExceptionHandler Biến Ngoại Lệ Thành Phản Hồi 404 Có Cấu Trúc
  // C04L05-03: Ca Biên abc Trả 400 — Và Vì Sao Không Nên Dùng Handler "Catch-All"
  // Chuyển 3 @ExceptionHandler sang exception/GlobalRestExceptionHandler.java
  // C04L06-01: Chuyển Handler Từ FeaturedEventRestController Sang @ControllerAdvice
}
