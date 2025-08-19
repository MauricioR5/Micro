package org.example.controller;

import org.example.model.Usuario;
import org.example.model.Rol;
import org.example.service.UsuarioService;
import org.example.service.RolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    @Autowired
    private UsuarioService usuarioService;
    @Autowired
    private RolService rolService;

    @GetMapping
    public List<Usuario> getAllUsuarios() {
        return usuarioService.getAllUsuarios();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuario> getUsuarioById(@PathVariable Integer id) {
        Optional<Usuario> usuario = usuarioService.getUsuarioById(id);
        return usuario.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Usuario> createUsuario(@RequestBody Usuario usuario) {
        // Si se envían roles, buscar los roles por nombre y asignarlos
        if (usuario.getRoles() != null && !usuario.getRoles().isEmpty()) {
            Set<Rol> rolesPersistidos = new HashSet<>();
            for (Rol rol : usuario.getRoles()) {
                Rol rolPersistido = rolService.getRolByNombre(rol.getNombre());
                if (rolPersistido != null) {
                    rolesPersistidos.add(rolPersistido);
                }
            }
            usuario.setRoles(rolesPersistidos);
        }
        Usuario savedUsuario = usuarioService.saveUsuario(usuario);
        return ResponseEntity.ok(savedUsuario);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUsuario(@PathVariable Integer id) {
        usuarioService.deleteUsuario(id);
        return ResponseEntity.noContent().build();
    }
}

