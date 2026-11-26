package com.ticketbox.springcoredemo.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ticketbox.springcoredemo.dao.EventDAO;

// C04L02-01: REST Controller Đầu Tiên — "Hello World!" Trên Backend TicketBox
// @RestController: giá trị trả về của mọi phương thức được ghi thẳng vào body của phản hồi
@RestController
// Tiền tố chung cho mọi endpoint trong class này
@RequestMapping("/api/test")
public class DemoRestController {

  // Record: lớp chỉ chứa dữ liệu (Java 16+); Jackson tự đổi thành object JSON
  public record AppInfo(String app, String version, boolean active) {
  }

  // C04L02-03: Nhận Yêu Cầu POST Có Body JSON
  // Dữ liệu client gửi lên: { "message": "..." }
  public record EchoRequest(String message) {
  }

  // Dữ liệu Backend trả về: { "echo": "...", "length": ... }
  public record EchoResponse(String echo, int length) {
  }

  // ! Tiêm EventDAO
  private final EventDAO eventDAO;

  // Constructor Injection: EventDAO là dependency bắt buộc của Controller
  @Autowired
  public DemoRestController(EventDAO eventDAO) {
    this.eventDAO = eventDAO;
  }

  // URL đầy đủ: /api/test/hello (tiền tố của class + đường dẫn của phương thức)
  @GetMapping("/hello")
  public String sayHello() {
    return "Hello World!";
  }

  // Trả về record -> Content-Type: application/json
  @GetMapping("/info")
  public AppInfo getInfo() {
    return new AppInfo("TicketBox", "1.0.0", true);
  }

  // Trả về số nguyên -> Content-Type: application/json (body là con số)
  @GetMapping("/events/count")
  public int countEvents() {
    return eventDAO.findAll().size();
  }

  // C04L02-03: Nhận Yêu Cầu POST Có Body JSON
  // Chỉ nhận POST; @RequestBody đổi JSON trong body thành EchoRequest
  @PostMapping("/echo")
  public EchoResponse echo(@RequestBody EchoRequest request) {
    String message = request.message() == null ? "" : request.message();
    return new EchoResponse(message, message.length());
  }
}
