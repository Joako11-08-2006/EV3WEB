package com.saborgourmet.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PedidosController {
    @GetMapping("/pedidos")
    public String pedidos() { return "redirect:http://localhost:5173/pedidos"; }
}