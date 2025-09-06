package br.futurodev.jmt.m2s11ex.repositorios;

import br.futurodev.jmt.m2s11ex.entidades.OrganizacaoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrganizacaoRepository extends JpaRepository<OrganizacaoEntity, Long> {
}
