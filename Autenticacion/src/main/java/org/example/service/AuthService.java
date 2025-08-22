package org.example.service;

import org.example.model.Usuario;
import org.example.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class AuthService {
    @Autowired
    private UsuarioRepository usuarioRepository;

    public Optional<Usuario> validarUsuario(String usuario, String contrasena) {
        Optional<Usuario> userOpt = usuarioRepository.findByUsuario(usuario);
        if (userOpt.isPresent() && userOpt.get().getContrasena().equals(contrasena)) {
            Usuario user = userOpt.get();
            if (user.getRoles() != null && user.getRoles().stream().anyMatch(r ->
                "SUPER_USUARIO".equalsIgnoreCase(r.getNombre()) ||
                "ADMIN".equalsIgnoreCase(r.getNombre()) ||
                "ADMISIONES".equalsIgnoreCase(r.getNombre())
            )) {
                return userOpt;
            }
        }
        return Optional.empty();
    }
}
