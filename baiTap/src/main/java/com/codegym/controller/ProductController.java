package com.codegym.controller;

import com.codegym.model.Cart;
import com.codegym.model.Product;
import com.codegym.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.Optional;

@Controller
@SessionAttributes("cart")
public class ProductController {

    @Autowired
    private IProductService productService;

    @ModelAttribute("cart")
    public Cart setupCart() {
        return new Cart();
    }

    @GetMapping({"/", "/shop"})
    public ModelAndView shop() {
        ModelAndView mv = new ModelAndView("shop");
        mv.addObject("products", productService.findAll());
        return mv;
    }

    @GetMapping("/product/{id}")
    public ModelAndView detail(@PathVariable Long id) {
        Optional<Product> p = productService.findById(id);
        if (p.isEmpty()) return new ModelAndView("error_404");

        ModelAndView mv = new ModelAndView("product_detail");
        mv.addObject("product", p.get());
        return mv;
    }

    @PostMapping("/add-to-cart")
    public String addToCart(@RequestParam Long productId,
                            @RequestParam(defaultValue = "1") int quantity,
                            @ModelAttribute("cart") Cart cart) {

        cart.add(productId, Math.max(1, quantity));
        return "redirect:/shopping-cart";
    }

    @GetMapping("/add/{id}")
    public String quickAdd(@PathVariable Long id,
                           @ModelAttribute("cart") Cart cart) {
        cart.add(id, 1);
        return "redirect:/shopping-cart";
    }
}
