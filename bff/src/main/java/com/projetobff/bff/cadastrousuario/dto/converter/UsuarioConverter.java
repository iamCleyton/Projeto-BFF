package com.projetobff.bff.cadastrousuario.dto.converter;

import com.projetobff.bff.cadastrousuario.dto.request.EnderecoRequestDto;
import com.projetobff.bff.cadastrousuario.dto.request.UsuarioRequestDto;
import com.projetobff.bff.cadastrousuario.dto.response.EnderecoResponseDto;
import com.projetobff.bff.cadastrousuario.dto.response.UsuarioResponseDto;
import com.projetobff.bff.cadastrousuario.entity.EnderecoEntity;
import com.projetobff.bff.cadastrousuario.entity.UsuarioEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class UsuarioConverter {

    public UsuarioEntity paraUsuarioEntity(UsuarioRequestDto usuarioDto) {
        return UsuarioEntity.builder()
                .nome(usuarioDto.getNome())
                .documento(usuarioDto.getDocumento())
                .email(usuarioDto.getEmail())
                .endereco(paraEnderecoEntity(usuarioDto.getEndereco()))
                .build();
    }


    private EnderecoEntity paraEnderecoEntity(EnderecoRequestDto enderecoDto) {
        return EnderecoEntity.builder()
                .rua(enderecoDto.getRua())
                .bairro(enderecoDto.getBairro())
                .cep(enderecoDto.getCep())
                .cidade(enderecoDto.getCidade())
                .numero(enderecoDto.getNumero())
                .complemento(enderecoDto.getComplemento())
                .build();
    }

    public UsuarioResponseDto paraUsuarioResponseDto(UsuarioEntity entity) {
        return UsuarioResponseDto.builder()
                .id(entity.getId())
                .nome(entity.getNome())
                .documento(entity.getDocumento())
                .email(entity.getEmail())
                .endereco(paraEnderecoResponseDto(entity.getEndereco()))
                .build();
    }


    private EnderecoResponseDto paraEnderecoResponseDto(EnderecoEntity entity) {
        return EnderecoResponseDto.builder()
                .rua(entity.getRua())
                .bairro(entity.getBairro())
                .cep(entity.getCep())
                .cidade(entity.getCidade())
                .numero(entity.getNumero())
                .complemento(entity.getComplemento())
                .build();
    }

}