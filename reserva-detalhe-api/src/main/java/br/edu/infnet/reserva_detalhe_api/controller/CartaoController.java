package br.edu.infnet.reserva_detalhe_api.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import br.edu.infnet.reserva_detalhe_api.model.domain.CartaoCredito;
import br.edu.infnet.reserva_detalhe_api.service.HospedeService;

@RestController
@RequestMapping("/api/cartao")
public class CartaoController {

    private final HospedeService hospedeService;

    public CartaoController(HospedeService hospedeService) {
        this.hospedeService = hospedeService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarOuCriarCartaoPorId(@PathVariable Long id) {

        CartaoCredito cartao = hospedeService.buscarPorId(id);

        if (cartao == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Cartão não encontrado para o ID: " + id);
        }

        return ResponseEntity.ok(cartao);
    }
}


