package com.codegym.controller;

import com.codegym.model.Cart;
import com.codegym.model.Product;
import com.codegym.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.*;

@Controller
public class ShoppingController {

    @Autowired
    private IProductService productService;

    @GetMapping("/shopping-cart")
    public ModelAndView showCart(@SessionAttribute("cart") Cart cart) {

        Map<Product, Integer> items = new LinkedHashMap<>();

        cart.getItems().forEach((id, qty) ->
                productService.findById(id).ifPresent(p -> items.put(p, qty))
        );

        ModelAndView mv = new ModelAndView("cart");
        mv.addObject("items", items);
        mv.addObject("cartTotal", calc(items));
        return mv;
    }

    private double calc(Map<Product, Integer> items) {
        return items.entrySet()
                .stream()
                .mapToDouble(e -> e.getKey().getPrice() * e.getValue())
                .sum();
    }

    @PostMapping("/cart/update")
    public String update(@RequestParam Long productId,
                         @RequestParam int quantity,
                         @SessionAttribute("cart") Cart cart) {
        cart.update(productId, quantity);
        return "redirect:/shopping-cart";
    }

    @PostMapping("/cart/remove")
    public String remove(@RequestParam Long productId,
                         @SessionAttribute("cart") Cart cart) {
        cart.remove(productId);
        return "redirect:/shopping-cart";
    }

    @GetMapping("/checkout")
    public ModelAndView checkout(@SessionAttribute("cart") Cart cart) {

        Map<Product, Integer> items = new LinkedHashMap<>();

        cart.getItems().forEach((id, qty) ->
                productService.findById(id).ifPresent(p -> items.put(p, qty))
        );

        ModelAndView mv = new ModelAndView("checkout");
        mv.addObject("items", items);
        mv.addObject("cartTotal", calc(items));
        return mv;
    }

    @PostMapping("/checkout/confirm")
    public String confirm(@SessionAttribute("cart") Cart cart) {
        cart.clear();
        return "redirect:/shop";
    }
}
