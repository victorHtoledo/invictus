package com.invictus.api.controller;

import com.invictus.api.model.Contato;
import com.invictus.api.repository.ContatoRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/contato")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ContatoController {
    
    private final ContatoRepository contatoRepository;
    
    @PostMapping("/enviar")
    public ResponseEntity<String> enviarContato(@Valid @RequestBody Contato contato) {
        contatoRepository.save(contato);
        return ResponseEntity.ok("Mensagem enviada com sucesso!");
    }
}