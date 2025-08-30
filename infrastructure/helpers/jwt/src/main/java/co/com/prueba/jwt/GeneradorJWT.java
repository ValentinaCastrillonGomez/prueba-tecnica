package co.com.prueba.jwt;

import co.com.prueba.model.generator.gateways.GeneradorRepository;
import co.com.prueba.model.user.User;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Repository;

import java.util.Date;

@Repository
public class GeneradorJWT implements GeneradorRepository {

    private static final String SECRET_KEY = "clave-secreta-muy-segura";

    @Override
    public String generar(User user) {
        Date now = new Date();
        Date expiry = new Date(now.getTime() + 86400000); // 24 horas

        return Jwts.builder()
                .setSubject(user.getEmail())
                .setIssuedAt(now)
                .setExpiration(expiry)
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY.getBytes())
                .compact();
    }
}
