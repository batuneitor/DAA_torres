package com.idat.cliente.infraestructure.entries;

import com.idat.cliente.domain.model.Cliente;
import com.idat.cliente.domain.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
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
@RequestMapping("/api/v1/instituto/clientes/")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public List<Cliente> getAllClientes() {
        return clienteService.findAll();
    }

    @GetMapping("/{uid}")
    public ResponseEntity<Cliente> getClienteById(@PathVariable("uid") String uid) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(clienteService.findById(uid));
    }

    @PostMapping
    public ResponseEntity<Cliente> createCliente(@RequestBody Cliente cliente) {
        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .body(clienteService.save(cliente));
    }

    @PutMapping("/{uid}")
    public ResponseEntity<Cliente> updateCliente(@PathVariable("uid") String uid, @RequestBody Cliente cliente) {
        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .body(clienteService.update(uid, cliente));
    }

    @DeleteMapping("/{uid}")
    public ResponseEntity<Void> deleteClienteById(@PathVariable("uid") String uid) {
        clienteService.delete(uid);
        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .build();
    }

}
