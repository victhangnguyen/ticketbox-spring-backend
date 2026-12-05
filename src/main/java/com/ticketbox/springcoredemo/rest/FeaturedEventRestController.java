// Path: src/main/java/com/ticketbox/springcoredemo/rest/FeaturedEventRestController.java
package com.ticketbox.springcoredemo.rest;

import com.ticketbox.springcoredemo.dto.FeaturedEvent;
import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// C04L03-01: Danh Sách Sự Kiện Nổi Bật — Từ List<FeaturedEvent> Thành Mảng JSON
@RestController
@RequestMapping("/api") // Tiền tố chung: URL đầy đủ là /api/featured-events
public class FeaturedEventRestController {

    // Trả về danh sách POJO; Jackson tự đổi thành mảng JSON
    @GetMapping("/featured-events")
    public List<FeaturedEvent> getFeaturedEvents() {
        // Dữ liệu đặt cứng cho bài minh họa (các bài sau sẽ lấy từ database)
        List<FeaturedEvent> events = new ArrayList<>();
        events.add(new FeaturedEvent("Music Festival 2026", "TicketBox Organizer", 500000));
        events.add(new FeaturedEvent("Hoi Cho Sach 2026", "NXB Tre", 0));
        events.add(new FeaturedEvent("Workshop Spring Boot", "Luv2code Academy", 300000));
        return events;
    }
}
