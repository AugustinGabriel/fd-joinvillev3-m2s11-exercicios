package br.futurodev.jmt.m2s11ex.dtos;

import br.futurodev.jmt.m2s11ex.enums.Perfil;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UsuarioRespostaDto {

    private Long id;
    private String nome;
    private String nomeUsuario;
    private Perfil perfil;

}
