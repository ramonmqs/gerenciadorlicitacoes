package com.glicitacoes.gerenciadorlicitacoes.modules.usuario.dto;

import com.glicitacoes.gerenciadorlicitacoes.modules.usuario.Perfil;

public record UsuarioResponseDTO(
        Long id,
        String nome,
        String email,
        Perfil perfil
) {
}
