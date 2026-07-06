package ufrn.edu.demo.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class JwtService {

    private final String segredo = "minha-chave-secreta-com-tamanho-suficiente-para-jwt";
    private final SecretKey chave = Keys.hmacShaKeyFor(segredo.getBytes(StandardCharsets.UTF_8));

    public String gerarToken(String username) {
        return Jwts.builder()
                .subject(username)
                .claim("role", "ADMIN")
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 3600000))
                .signWith(chave)
                .compact();
    }

    public DadosToken validarToken(String token) {
        var claims = Jwts.parser()
                .verifyWith(chave)
                .build()
                .parseSignedClaims(token)
                .getPayload();

        return new DadosToken(
                claims.getSubject(),
                claims.get("role", String.class)
        );
    }

    public record DadosToken(String username, String role) {
    }
}
