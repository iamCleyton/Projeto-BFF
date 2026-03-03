package com.projetobff.bff.cadastrousuario.dto.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class UsuarioResponseDto {

    private Long id;

    private String nome;

    private String email;

    private String documento;

    private EnderecoResponseDto endereco;

}
