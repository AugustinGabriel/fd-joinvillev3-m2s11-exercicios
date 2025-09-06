package br.futurodev.jmt.m2s11ex.servicos;

import br.futurodev.jmt.m2s11ex.configs.JwtConfig;
import br.futurodev.jmt.m2s11ex.dtos.LoginRequisicaoDto;
import br.futurodev.jmt.m2s11ex.dtos.LoginRespostaDto;
import br.futurodev.jmt.m2s11ex.entidades.UsuarioEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Base64;

@Service
@RequiredArgsConstructor
public class LoginServiceImpl implements LoginService {

    private final JwtConfig jwtConfig;
    private final AuthenticationManager authenticationManager;

    @Override
    public LoginRespostaDto autenticar(LoginRequisicaoDto dto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        dto.nomeUsuario(), dto.senha()
                )
        );

        if (authentication == null || !authentication.isAuthenticated()) {
            throw new BadCredentialsException("Nome de usuário ou senha inválidos!");
        }

        UsuarioEntity usuario = (UsuarioEntity) authentication.getPrincipal();

        String token = jwtConfig.gerarJwt(usuario);

        return LoginRespostaDto.builder()
                .tipo("Bearer")
                .token(token)
                .build();
    }

}
