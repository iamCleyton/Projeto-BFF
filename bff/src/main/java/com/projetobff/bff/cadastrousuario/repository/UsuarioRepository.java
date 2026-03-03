package com.projetobff.bff.cadastrousuario.repository;

import com.projetobff.bff.cadastrousuario.entity.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Long> {
    UsuarioEntity findByEmail(String email);

    @Transactional
    void deleteByEmail(String email);
}
