package com.parda.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
import java.util.Map;

@Controller
public class BrandController {

    @GetMapping("/")
    public String index(Model model) {
        // Dados estruturados das marcas do Grupo PARDÁ
        List<Map<String, String>> brands = List.of(
            Map.of("name", "PARDÁ", "desc", "Roupas femininas com elegância e propósito."),
            Map.of("name", "PARDÁ CRIA", "desc", "Vestuário infantil e brinquedos artesanais."),
            Map.of("name", "PARDÁ GALA", "desc", "Trajes de festas sob medida e locação."),
            Map.of("name", "CASA KREN", "desc", "Decoração, texturas e objetos com identidade."),
            Map.of("name", "UMAMA", "desc", "Roupas pensadas para a gestação e pós-parto.")
        );

        model.addAttribute("brands", brands);
        return "index";
    }
}