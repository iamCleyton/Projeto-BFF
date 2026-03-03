package com.projetobff.bff.cadastrousuario.dto.request;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class UsuarioRequestDto {

    private String nome;

    private String email;

    private String documento;

    private EnderecoRequestDto endereco;

}
