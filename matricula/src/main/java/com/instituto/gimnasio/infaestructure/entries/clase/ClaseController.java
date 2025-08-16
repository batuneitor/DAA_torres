package com.instituto.gimnasio.infaestructure.entries.clase;

import com.instituto.gimnasio.domain.model.clase.Clase;
import com.instituto.gimnasio.domain.service.clase.ClaseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/instituto/gimnasio/clase/")
public class ClaseController {

    private final ClaseService claseService;

    public ClaseController(ClaseService claseService) {
        this.claseService = claseService;
    }

    @GetMapping
    public ResponseEntity<List<Clase>> findAll() {
        return ResponseEntity.ok(claseService.findAll());
    }

    @GetMapping("/{uid}")
    public ResponseEntity<Clase> findById(String uid) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(claseService.findById(uid));
    }

    @PostMapping
    public ResponseEntity<Clase> save(@RequestBody Clase clase) {
        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .body(claseService.save(clase));
    }

}
