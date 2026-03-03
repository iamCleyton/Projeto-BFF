package com.pagamento.pagamento.infrastructure.client;

import com.pagamento.pagamento.controller.request.CartaoRequestDto;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class PagamentoClient {

    public boolean verificaCartao(CartaoRequestDto cartaoRequestDto) {
        if (cartaoRequestDto.getNumeroCartao().endsWith("8080")) {
            return true;
        }
        return false;
    }
}
