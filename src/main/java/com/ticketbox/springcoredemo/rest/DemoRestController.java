package com.ticketbox.springcoredemo.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// C04L02-01: REST Controller Đầu Tiên — "Hello World!" Trên Backend TicketBox
// @RestController: giá trị trả về của mọi phương thức được ghi thẳng vào body của phản hồi
@RestController
// Tiền tố chung cho mọi endpoint trong class này
@RequestMapping("/api/test")
public class DemoRestController {

    // URL đầy đủ: /api/test/hello (tiền tố của class + đường dẫn của phương thức)
    @GetMapping("/hello")
    public String sayHello() {
        return "Hello World!";
    }
}

