package com.restaurant.it210session09bai2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomePage {
    @GetMapping("/home")
    public String homePage(
            @CookieValue(value = "guest_name", defaultValue = "Khách lạ") String guestName,
            Model model) {

        model.addAttribute("msg", "Chào mừng " + guestName + " trở lại!");
        return "home-page";
    }
}
//Phân tích logic
//if (guestName == null) ở bên trong hàm lại hoàn toàn vô dụng và không bao giờ được chạy tới trong trường hợp khách truy cập lần đầu?
//Nguyen nhan:
//vì khong dùng tới