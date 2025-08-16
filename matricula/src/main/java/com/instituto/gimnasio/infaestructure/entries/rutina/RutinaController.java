package com.instituto.gimnasio.infaestructure.entries.rutina;

import com.instituto.gimnasio.domain.model.rutina.Rutina;
import com.instituto.gimnasio.domain.service.rutina.RutinaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/instituto/gimnasio/rutina/")
public class RutinaController {

    private final RutinaService rutinaService;

    public RutinaController(RutinaService rutinaService) {
        this.rutinaService = rutinaService;
    }

    @GetMapping
    public ResponseEntity<List<Rutina>> findAll() {
        return ResponseEntity.ok(rutinaService.findAll());
    }

    @GetMapping("/{uid}")
    public ResponseEntity<Rutina> findByUid(@PathVariable("uid") String uid) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(rutinaService.findById(uid));
    }

    @PostMapping
    public ResponseEntity<Rutina> create(@RequestBody Rutina rutina) {
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(rutinaService.save(rutina));
    }
}
