package com.entra21.aula2.controller;

import org.springframework.web.bind.annotation.RestController;

import com.entra21.aula2.model.Mensagem;

import org.springframework.web.bind.annotation.GetMapping;



@RestController
public class MensagemController {
    @GetMapping("/api/mensagem")
    public Mensagem mensagem() {
        return new Mensagem("Ola API Spring");
    }
    
}
