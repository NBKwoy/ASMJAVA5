package com.poly.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class ProductController {

    @RequestMapping("/")
    public String index() {
        return "user/home";
    }

    @RequestMapping("/product/detail/{id}")
    public String detail() {
        return "user/product-detail";
    }
    
    @RequestMapping("/cart/view")
    public String viewCart() {
        return "user/cart"; // Bạn tự tạo thêm file cart.html tương tự nhé
    }
}