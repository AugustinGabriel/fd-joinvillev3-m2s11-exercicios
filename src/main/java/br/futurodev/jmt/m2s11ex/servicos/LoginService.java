package br.futurodev.jmt.m2s11ex.servicos;

import br.futurodev.jmt.m2s11ex.dtos.LoginRequisicaoDto;
import br.futurodev.jmt.m2s11ex.dtos.LoginRespostaDto;

public interface LoginService {

    LoginRespostaDto autenticar(LoginRequisicaoDto dto);

}
