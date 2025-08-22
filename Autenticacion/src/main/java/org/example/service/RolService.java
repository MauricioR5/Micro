package org.example.service;

import org.example.model.Rol;
import org.example.repository.RolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class RolService {
    @Autowired
    private RolRepository rolRepository;

    private static final Set<String> ROLES_PERMITIDOS = Set.of("SUPER_USUARIO", "ADMIN", "ADMISIONES");

    public List<Rol> getAllRoles() {
        return rolRepository.findAll();
    }

    public Optional<Rol> getRolById(Integer id) {
        return rolRepository.findById(id);
    }

    public Rol getRolByNombre(String nombre) {
        return rolRepository.findByNombre(nombre);
    }

    public Rol saveRol(Rol rol) {
        if (!ROLES_PERMITIDOS.contains(rol.getNombre())) {
            throw new IllegalArgumentException("Rol no permitido: " + rol.getNombre());
        }
        return rolRepository.save(rol);
    }

    public void deleteRol(Integer id) {
        rolRepository.deleteById(id);
    }

    public boolean isRolPermitido(String nombre) {
        return ROLES_PERMITIDOS.contains(nombre);
    }
}
