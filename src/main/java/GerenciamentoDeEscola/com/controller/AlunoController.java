package GerenciamentoDeEscola.com.controller;

import GerenciamentoDeEscola.com.model.entity.Aluno;
import GerenciamentoDeEscola.com.repository.AlunoRepository;
import GerenciamentoDeEscola.com.service.AlunoService;
import lombok.val;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/aluno")
public class AlunoController {

    @Autowired
    private AlunoService service;


    @GetMapping
    public ResponseEntity<List<Aluno>> listaTodos() {
        List<Aluno> lista = service.listaTodos();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/buscar/{id}")
    public ResponseEntity<Aluno> buscarPeloId(@PathVariable Long id) {
        Aluno buscarPeloId = service.buscarPeloId(id);
        return ResponseEntity.ok(buscarPeloId);
    }

    @PostMapping("/cadastra")
    public ResponseEntity<Aluno> cadastrar(@RequestBody Aluno aluno) {
        Aluno novoAluno = service.cadastrar(aluno);
        return ResponseEntity.ok(novoAluno);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Aluno> atualizar( @RequestBody Aluno aluno,@PathVariable Long id) {
        Aluno alunoExistente = service.atualizar(id, aluno);
        return ResponseEntity.ok(alunoExistente);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        service.deletar(id);
    }
}
