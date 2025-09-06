package br.futurodev.jmt.m2s11ex.dtos;

import br.futurodev.jmt.m2s11ex.enums.Perfil;

public record UsuarioRequisicaoDto(
        String nome,
        String nomeUsuario,
        String senha,
        Perfil perfil
) {
}
