package com.pagamento.pagamento.business;

import com.pagamento.pagamento.controller.request.CartaoRequestDto;
import com.pagamento.pagamento.infrastructure.client.PagamentoClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PagamentoService {

    private final PagamentoClient pagamentoClient;

    public Boolean verificaPagamento(CartaoRequestDto cartaoRequestDto) {
        return pagamentoClient.verificaCartao(cartaoRequestDto);
    }
}
