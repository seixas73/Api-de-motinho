package br.senac.artur.moto_api.controllers;


import br.senac.artur.moto_api.DTOs.MotinhosRequestDTO;
import br.senac.artur.moto_api.entidades.Motinhos;
import br.senac.artur.moto_api.repositorios.MotinhosRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/Motinhos")
public class MotinhosController {

    private MotinhosRepository motinhosRepository;

    public MotinhosController(MotinhosRepository motinhosRepository) { this.motinhosRepository = motinhosRepository; }

    @GetMapping("/listar")
    public ResponseEntity<List<Motinhos>> listar(){
        List<Motinhos> motinhosList = motinhosRepository.findAll();

        if (motinhosList.isEmpty()){
            return ResponseEntity.status(204).body(null);
        }

        return ResponseEntity.ok(motinhosList);
    }

    @PostMapping("/criar")
    public ResponseEntity<Motinhos> criar(@RequestBody MotinhosRequestDTO motinho) {

        Motinhos motinhoPersist = new Motinhos();
        motinhoPersist.setMarca(motinho.getMarca());
        motinhoPersist.setModelo(motinho.getModelo());

        Motinhos retorno = motinhosRepository.save(motinhoPersist);

        return ResponseEntity.ok(retorno);
    }

    @PutMapping("/atualizar/{id}")
    public ResponseEntity<Motinhos> atualizar(@RequestBody MotinhosRequestDTO motinho, @PathVariable Long id){

        if (motinhosRepository.existsById(id)) {
            Motinhos motinhoPersist = new Motinhos();
            motinhoPersist.setMarca(motinho.getMarca());
            motinhoPersist.setModelo(motinho.getModelo());
            motinhoPersist.setId(id);

            Motinhos retorno = motinhosRepository.save(motinhoPersist);

            return ResponseEntity.ok(retorno);
        }
        return ResponseEntity.badRequest().body(null);
    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){

        if (motinhosRepository.existsById(id)){
            motinhosRepository.deleteById(id);

            return ResponseEntity.ok(null);
        }
        return ResponseEntity.badRequest().body(null);
    }
    
}
