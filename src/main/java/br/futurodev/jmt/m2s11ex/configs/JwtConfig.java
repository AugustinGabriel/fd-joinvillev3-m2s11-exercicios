package br.futurodev.jmt.m2s11ex.configs;

import br.futurodev.jmt.m2s11ex.entidades.UsuarioEntity;
import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtConfig {

    // Chave precise ter no mínimo 64 caracteres
    private final String CHAVE_SECRETA = "sB9R0VwqlXBZgUti5YIjAXNC8G1XMoc1IQvYZDbNvub9hP4HNAeDazKiUcrobA6hRP97nZr469gsGju2";

    public boolean validarToken(String token) {
        try {
            parseClaims(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

    public String extrairNomeUsuario(String token) {
        return parseClaims(token)
                .getBody()
                .getSubject();
    }

    public Jws<Claims> parseClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getChaveSecreta())
                .build()
                .parseClaimsJws(token);
    }

    public String gerarJwt(UsuarioEntity usuario) {
        return Jwts.builder()
                .setSubject(usuario.getUsername())
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10)) // -> 10 horas
                .claim("id", usuario.getId())
                .claim("nome", usuario.getNome())
                .claim("nomeUsuario", usuario.getNomeUsuario())
                .claim("perfil", usuario.getPerfil())
                .signWith(getChaveSecreta(), SignatureAlgorithm.HS256)
                .compact();
    }

    // Gera a chave para assinar o token
    private Key getChaveSecreta() {
        byte[] keyBytes = Decoders.BASE64.decode(CHAVE_SECRETA);
        return Keys.hmacShaKeyFor(keyBytes);
    }

}
