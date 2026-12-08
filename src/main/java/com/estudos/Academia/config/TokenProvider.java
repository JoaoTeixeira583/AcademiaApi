package com.estudos.Academia.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class TokenProvider {

    // ler a chave secreta  do application proprietes
    @Value("${jwt.secret}")
    private String key;

    // ler a expiração do token
    @Value("${jwt.expiration}")
    private Long expirationTime;

    // metodo que transforma a chave secreta em uma chave criptográfica para o JJWT
    private SecretKey getSigningKey(){
        // key.getBytes() converte a chave em texto  em bytes
        return Keys.hmacShaKeyFor(key.getBytes());
    }

    // meotodo que monta e assina o JWT
    public String buildToken(String username){
       // registra o token está sendo criado
        Date now = new Date();
        // calcula quando ele vence o token
        Date expiration = new Date(now.getTime() + expirationTime);

        // monta o JWT
        return Jwts.builder()
                // grava o email do usuário
                .subject(username)
                // registra quando foi criado
                .issuedAt(now)
                // defina quando o expiration do token
                .expiration(expiration)
                // assina o token com a chev secreta
                .signWith(getSigningKey())
                .compact();
    }

    // para gerar um token
    // O método recebe o Authentication que representa o usuário depois que o Spring Security conferiu as credenciais.
    public String generateToken(Authentication authentication){
        // pega a identidade autenticada
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        // pega o username configurado no UsuarioDetailsService
        // buildToken(...) monta e assina o JWT usando esse e-mail e retorna o token como String.
        return buildToken(userDetails.getUsername());
    }

    // verifica a assinatura com a mesma chave usada para assina-al
    private Claims extractClaims(String token){
        return Jwts.parser()
                // verificar a chave do token
                .verifyWith(getSigningKey())
                .build()
                // analisa o token
                .parseSignedClaims(token)
                // pegar o paylod
                .getPayload();
    }

    // recebe o JWT como texto e devolve o username guardado nele
    public String extractUsername(String token){
        // extractClaims(token) analisa o token, verifica a assinatura e confere a validade, incluindo a expiração.
        // getSubject() lê o campo subject do payload.
        // Como em buildToken você gravou o e-mail no subject, o retorno é o e-mail do usuário.
        return extractClaims(token).getSubject();
    }

    public  boolean isValid(String token){
       try {
           extractClaims(token);
           return true;
       } catch (Exception e) {
           return false;
       }
    }
}
