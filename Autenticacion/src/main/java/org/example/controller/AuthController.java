package org.example.controller;

import org.example.dto.LoginRequestDto;
import org.example.dto.LoginResponseDto;
import org.example.model.Usuario;
import org.example.service.AuthService;
import org.example.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.Optional;


@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public LoginResponseDto login(@RequestBody LoginRequestDto loginRequest) {
        Optional<Usuario> usuarioOpt = authService.validarUsuario(loginRequest.getUsuario(), loginRequest.getContrasena());
        if (usuarioOpt.isPresent()) {
            String token = JwtUtil.generateToken(usuarioOpt.get());
            return new LoginResponseDto("Login exitoso", true, token);
        } else {
            return new LoginResponseDto("Usuario o contraseña incorrectos", false, null);
        }
    }

    @PostMapping("/logout")
    public LoginResponseDto logout() {
        return new LoginResponseDto("Logout exitoso", true, null);
    }
}
