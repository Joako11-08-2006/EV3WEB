package com.saborgourmet.app.controller;

import com.saborgourmet.app.model.Mesa;
import com.saborgourmet.app.service.MesaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class AdminController {
    private final MesaService mesaService;

    @GetMapping("/admin")
    public String admin(Model model) {
        // La UI de Admin vive en el frontend; redirigimos allí
        return "redirect:http://localhost:5173/admin";
    }

    // Acción de ejemplo para auditoría: crear mesa
    @PostMapping("/admin/mesas/crear")
    public String crearMesa(@RequestParam Integer numero, @RequestParam(required=false) Integer capacidad) {
        Mesa m = Mesa.builder().numero(numero).capacidad(capacidad).build();
        mesaService.crear(m);
        return "redirect:/admin";
    }
}