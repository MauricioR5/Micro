package org.example.util;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.security.Keys;
import org.example.model.Usuario;
import org.example.model.Rol;
import java.util.Date;
import java.util.stream.Collectors;
import java.security.Key;

public class JwtUtil {
    private static final String SECRET_KEY = "supersecretkeysupersecretkeysupersecretkey"; // mínimo 32 bytes
    private static final long EXPIRATION_TIME = 86400000; // 1 día en ms

    private static Key getSigningKey() {
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
    }

    public static String generateToken(Usuario usuario) {
        String roles = usuario.getRoles().stream()
            .map(Rol::getNombre)
            .collect(Collectors.joining(","));
        return Jwts.builder()
            .setSubject(usuario.getUsuario())
            .claim("roles", roles)
            .setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
            .signWith(getSigningKey(), SignatureAlgorithm.HS256)
            .compact();
    }

    public static Claims validateToken(String token) {
        try {
            return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
        } catch (JwtException e) {
            return null;
        }
    }
}
