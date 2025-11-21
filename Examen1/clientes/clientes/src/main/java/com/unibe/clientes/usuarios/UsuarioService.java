package com.unibe.clientes.usuarios;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    // Listar todos
    public List<Usuarios> findAll() {
        return usuarioRepository.findAll();
    }

    // Buscar por ID
    public Optional<Usuarios> findById(Long id) {
        return usuarioRepository.findById(id);
    }

    // Buscar por nombre
    public Optional<Usuarios> findByName(String name) {
        return usuarioRepository.findByNombre(name);
    }

    // Guardar usuario
    public Usuarios save(Usuarios entity) {
        return usuarioRepository.save(entity);
    }

    // PUT: Actualización completa
    public Optional<Usuarios> update(Long id, Usuarios usuarios) {
        return usuarioRepository.findById(id).map(existing -> {

            existing.setNombre(usuarios.getNombre());
            existing.setDescripcion(usuarios.getDescripcion());
            existing.setFechaInicio(usuarios.getFechaInicio());
            existing.setFechaFin(usuarios.getFechaFin());
            existing.setEstado(usuarios.getEstado());

            return usuarioRepository.save(existing);
        });
    }

    // PATCH: Actualización parcial
    public Optional<Usuarios> patch(Long id, Map<String, Object> updates) {
        return usuarioRepository.findById(id).map(existing -> {

            updates.forEach((key, value) -> {
                switch (key) {
                    case "nombre" -> existing.setNombre((String) value);
                    case "descripcion" -> existing.setDescripcion((String) value);
                    case "fechaInicio" ->
                            existing.setFechaInicio(LocalDate.parse((String) value));
                    case "fechaFin" ->
                            existing.setFechaFin(LocalDate.parse((String) value));
                    case "estado" -> existing.setEstado((Boolean) value);
                }
            });

            return usuarioRepository.save(existing);
        });
    }

    // DELETE
    public void delete(Long id) {
        usuarioRepository.deleteById(id);
    }
}
