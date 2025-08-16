package com.idat.entrenador.infraestructure.entries;

import com.idat.entrenador.domain.model.Entrenador;
import com.idat.entrenador.domain.service.EntrenadorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/instituto/personal/")
public class EntrenadorController {

    private final EntrenadorService entrenadorService;

    public EntrenadorController(EntrenadorService entrenadorService) {
        this.entrenadorService = entrenadorService;
    }

    @GetMapping
    ResponseEntity<List<Entrenador>> findAll() {
        return ResponseEntity.ok(entrenadorService.findAll());
    }

    @GetMapping("/{uid}")
    ResponseEntity<Entrenador> findByUid(@PathVariable("uid") String uid) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(entrenadorService.findById(uid));
    }

    @PostMapping
    ResponseEntity<Entrenador> create(@RequestBody Entrenador entrenador) {
        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .body(entrenadorService.save(entrenador));
    }

    @PutMapping("/{uid}")
    ResponseEntity<Entrenador>  update(@PathVariable("uid") String uid, @RequestBody Entrenador entrenador) {
        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .body(entrenadorService.update(uid, entrenador));
    }

    @DeleteMapping("/{uid}")
    ResponseEntity<Void>  delete(@PathVariable("uid") String uid) {
        entrenadorService.delete(uid);
        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .build();
    }
}
