package com.projetobff.bff.cadastrousuario.business;

import com.projetobff.bff.cadastrousuario.dto.converter.UsuarioConverter;
import com.projetobff.bff.cadastrousuario.dto.request.UsuarioRequestDto;
import com.projetobff.bff.cadastrousuario.dto.response.UsuarioResponseDto;
import com.projetobff.bff.cadastrousuario.entity.UsuarioEntity;
import com.projetobff.bff.cadastrousuario.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioConverter usuarioConverter;

    public UsuarioEntity salvaUsuario(UsuarioEntity usuarioEntity) {
       return usuarioRepository.saveAndFlush(usuarioEntity);
    }

    public UsuarioResponseDto gravarUsuario (UsuarioRequestDto usuarioRequestDto) {
        try {
            UsuarioEntity usuarioEntity = salvaUsuario(usuarioConverter.paraUsuarioEntity(usuarioRequestDto));
            return usuarioConverter.paraUsuarioResponseDto(usuarioEntity);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao gravar dados do Usuario");
        }
    }

    public UsuarioResponseDto buscaDadosUsuario(String email) {
        return usuarioConverter.paraUsuarioResponseDto(usuarioRepository.findByEmail(email));

    }

    public void deletaDadosUsuario(String email) {
        usuarioRepository.deleteByEmail(email);
    }




}
