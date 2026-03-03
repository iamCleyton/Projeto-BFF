package com.pagamento.pagamento.controller;

import com.pagamento.pagamento.business.PagamentoService;
import com.pagamento.pagamento.controller.request.CartaoRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
@RequestMapping("/pagamento")
public class PagamentoController {

    private final PagamentoService pagamentoService;

    @PostMapping
    public ResponseEntity<Boolean> verificaPagamento(@RequestBody CartaoRequestDto cartaoRequestDto) {
        return ResponseEntity.ok(pagamentoService.verificaPagamento(cartaoRequestDto));
    }
}
