package com.saborgourmet.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class InventarioController {
    @GetMapping("/inventario")
    public String inventario() { return "redirect:http://localhost:5173/inventario"; }
}