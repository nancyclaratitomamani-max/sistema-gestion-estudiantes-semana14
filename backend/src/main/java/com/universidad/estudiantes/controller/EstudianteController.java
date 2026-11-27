package com.universidad.estudiantes.controller;

import com.universidad.estudiantes.entity.Estudiante;
import com.universidad.estudiantes.repository.EstudianteRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = {"http://localhost:5500", "http://127.0.0.1:5500"})
@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {

    private final EstudianteRepository repositorio;

    public EstudianteController(EstudianteRepository repositorio) {
        this.repositorio = repositorio;
    }

    @PostMapping
    public ResponseEntity<Estudiante> registrar(@RequestBody Estudiante estudiante) {
        return ResponseEntity.status(201).body(repositorio.save(estudiante));
    }

    @GetMapping
    public List<Estudiante> listar() {
        return repositorio.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Estudiante> buscar(@PathVariable Long id) {
        return repositorio.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Estudiante> actualizar(@PathVariable Long id, @RequestBody Estudiante datos) {
        return repositorio.findById(id).map(estudiante -> {
            estudiante.setNombres(datos.getNombres());
            estudiante.setApellidos(datos.getApellidos());
            estudiante.setDni(datos.getDni());          // NUEVO
            estudiante.setCorreo(datos.getCorreo());
            estudiante.setCarrera(datos.getCarrera());
            return ResponseEntity.ok(repositorio.save(estudiante));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!repositorio.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repositorio.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
