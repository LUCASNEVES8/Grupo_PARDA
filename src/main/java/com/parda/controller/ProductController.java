package com.parda.controller;

import com.parda.model.Product;
import com.parda.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/produtos")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Atualizado para aceitar um produto selecionado para edição opcionalmente
    @GetMapping
    public String adminPage(Model model, @ModelAttribute("newProduct") Product product) {
        model.addAttribute("products", productService.findAll());
        
        // Se o objeto não tiver ID (ou seja, não veio da rota de edição), criamos um novo vazio
        if (product.getId() == null) {
            model.addAttribute("newProduct", new Product());
        }
        return "admin-produtos";
    }

    @PostMapping("/salvar")
    public String saveProduct(@ModelAttribute("newProduct") Product product) {
        // O método .save() do JpaRepository faz o "Upsert": 
        // Se o ID já existir, ele atualiza. Se o ID for nulo, ele cria um novo.
        productService.save(product);
        return "redirect:/admin/produtos";
    }

    @GetMapping("/deletar/{id}")
    public String deleteProduct(@PathVariable("id") Long id) {
        productService.deleteById(id);
        return "redirect:/admin/produtos";
    }

    // Nova rota para carregar os dados no formulário
    @GetMapping("/editar/{id}")
    public String editProduct(@PathVariable("id") Long id, Model model) {
        Product productToEdit = productService.findById(id);
        model.addAttribute("newProduct", productToEdit); // Passa o produto encontrado para o formulário
        model.addAttribute("products", productService.findAll()); // Mantém a lista atualizada abaixo
        return "admin-produtos";
    }
}