package com.projetobff.bff.cadastrousuario.controller;


import com.projetobff.bff.cadastrousuario.business.UsuarioService;
import com.projetobff.bff.cadastrousuario.dto.request.UsuarioRequestDto;
import com.projetobff.bff.cadastrousuario.dto.response.UsuarioResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/user")
@RequiredArgsConstructor
public class UsuarioController {


    private final UsuarioService usuarioService;

    @PostMapping()
    public ResponseEntity<UsuarioResponseDto> gravarDadosUsuario(@RequestBody UsuarioRequestDto usuarioRequestDto) {
        return ResponseEntity.ok(usuarioService.gravarUsuario(usuarioRequestDto));
    }

    @GetMapping()
    public ResponseEntity<UsuarioResponseDto> buscaUsuarioPorEmail(@RequestParam ("email") String email) {
        return ResponseEntity.ok(usuarioService.buscaDadosUsuario(email));
    }

    @DeleteMapping()
    public ResponseEntity<UsuarioResponseDto> deletaDadosUsuario(@RequestParam ("email") String email) {
        return ResponseEntity.accepted().build();
    }


}
