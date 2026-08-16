package com.entra21.olaspring;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OlaSpringController {
    

    @GetMapping("/")
    public String home() {
        return "Ola spring";
    }

    @GetMapping("/ola")
    public String ola(@RequestParam(required = false) String nome) {
        if(nome!=null) {
            return "Olá " + nome;
        } 
        
        return "Olá visitante";
    }

    @GetMapping("/soma")
    public String bemVindo(@RequestParam int val1, int val2) {
        return "Soma = " + (val1+val2);
    }

    @GetMapping("/perfil/{nome}/{idade}")
    public String perfil(@PathVariable String nome, @PathVariable int idade) {
        return "Perfil de " + nome + " que tem " + idade + " anos";
    }

    @GetMapping("/calc/{a}/{b}/{op}")
    public String calc(@PathVariable double a, 
                       @PathVariable double b, 
                       @PathVariable String op) {

        if (op.equals("soma")) {
            return "Soma = " + (a + b);
        } else if (op.equals("sub")) {
            return "Subtração = " + (a - b);
        } else if (op.equals("mul")) {
            return "Soma = " + (a * b);
        } else if (op.equals("div")) {
            if (a == 0 || b == 0) {
                return "Não é possível dividir por 0!";
            }
            return "Soma = " + (a / b);
        }
        return "Parametro de operação não informado corretamente!";
    }

    @GetMapping("/usuario/{id}/pedidos/{pedidoId}")
    public String pedidoUsuario(@PathVariable int id, @PathVariable int pedidoId) {
        return "Usuario " + id + ", pedido " + pedidoId + " encontrado.";
    }

    @GetMapping("/frete/{peso}/{distancia}")
    public String frete(@PathVariable double peso, @PathVariable double distancia, @RequestParam boolean urgente) {
        if (!urgente) {
            double preco = (peso * distancia * 0.5) + (peso * distancia * 0.5)*.2;
            return "O preço final da encomenda é R$" + preco;
        } else {
            double preco = (peso * distancia * 0.5) + (peso * distancia * 0.5)*.2;
            return "O preço final da encomenda é R$" + preco;
        }
        
    }
}
