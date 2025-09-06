package br.futurodev.jmt.m2s11ex.servicos;

import br.futurodev.jmt.m2s11ex.dtos.OrganizacaoRequisicaoDto;
import br.futurodev.jmt.m2s11ex.dtos.OrganizacaoRespostaDto;

import java.util.List;

public interface OrganizacaoService {

    OrganizacaoRespostaDto buscarPorId(Long id);
    List<OrganizacaoRespostaDto> buscarTodos();

    OrganizacaoRespostaDto criar(OrganizacaoRequisicaoDto dto);
    OrganizacaoRespostaDto alterar(Long id, OrganizacaoRequisicaoDto dto);

    void excluir(Long id);

}
