package com.example.teste_JDBC.controller;

import com.example.teste_JDBC.model.Tabela;
import com.example.teste_JDBC.service.TabelaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/tabela")
@RequiredArgsConstructor
public class TabelaController {
    private final TabelaService service = new TabelaService();
    @GetMapping
    public ResponseEntity<List<Tabela>> listar(){
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tabela> buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Tabela> salvar(@RequestBody Tabela tabela){
        return ResponseEntity.ok(service.salvar(tabela));
    }

    @PutMapping
    public ResponseEntity<Tabela> atualizar(@RequestBody Tabela tabela){
        return ResponseEntity.ok(service.atualizar(tabela));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
