package com.saborgourmet.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class VentasController {
    @GetMapping("/ventas")
    public String ventas() { return "redirect:http://localhost:5173/ventas"; }
}