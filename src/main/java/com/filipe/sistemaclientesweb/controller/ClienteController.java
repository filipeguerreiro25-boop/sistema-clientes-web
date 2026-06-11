package com.filipe.sistemaclientesweb.controller;

import com.filipe.sistemaclientesweb.model.Cliente;
import com.filipe.sistemaclientesweb.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ClienteController {

    @Autowired
    private ClienteService service;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/cadastro")
    public String cadastro(Model model) {
        model.addAttribute("cliente", new Cliente());
        return "cadastro";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Cliente cliente) {
        service.salvar(cliente);
        return "redirect:/listagem";
    }

    @GetMapping("/listagem")
    public String listagem(Model model) {
        model.addAttribute("clientes", service.listarTodos());
        return "listagem";
    }

    @GetMapping("/excluir/{cpf}")
    public String excluir(@PathVariable String cpf) {
        service.excluir(cpf);
        return "redirect:/listagem";
    }
}