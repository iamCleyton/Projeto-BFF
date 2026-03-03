package com.pagamento.pagamento.controller.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CartaoRequestDto {

    private String nome;
    private String numeroCartao;
    private String mes;
    private String ano;
    private String ccv;
    private EnderecoRequestDto enderecoRequestDto;

}
