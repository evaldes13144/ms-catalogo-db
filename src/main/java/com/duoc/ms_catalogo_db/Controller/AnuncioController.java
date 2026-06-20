package com.duoc.ms_catalogo_db.Controller;
import com.duoc.ms_catalogo_db.Model.Entity.AnuncioServicio;
import com.duoc.ms_catalogo_db.Repository.AnuncioServicioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/db/catalog")
public class AnuncioController {

    @Autowired
    private AnuncioServicioRepository repository;

    @PostMapping
    public ResponseEntity<AnuncioServicio> guardar(@RequestBody AnuncioServicio anuncio) {
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(anuncio));
    }

    @GetMapping
    public ResponseEntity<List<AnuncioServicio>> listarTodos() {
        return ResponseEntity.ok(repository.findAll());
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<AnuncioServicio>> buscarPorCiudad(@RequestParam String ciudad) {
        return ResponseEntity.ok(repository.findByUbicacionCiudadAndEstado(ciudad, "DISPONIBLE"));
    }
}
