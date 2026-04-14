package GerenciamentoDeEscola.com.service;

import GerenciamentoDeEscola.com.model.entity.Aluno;
import GerenciamentoDeEscola.com.repository.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlunoService {

    @Autowired
    private AlunoRepository repository;

    public List<Aluno> listaTodos() {
        return repository.findAll();
    }

    public Aluno buscarPeloId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));
    }

    public Aluno cadastrar(Aluno aluno) {
        Aluno novoAluno = new Aluno();

        novoAluno.setNomeCompleto(aluno.getNomeCompleto());
        novoAluno.setIdade(aluno.getIdade());
        novoAluno.setDataDeNascimento(aluno.getDataDeNascimento());

        return repository.save(novoAluno);
    }

    public Aluno atualizar(Long id, Aluno alunoAtualizado) {
        Aluno alunoExistente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado com este ID!"));

        alunoExistente.setNomeCompleto(alunoAtualizado.getNomeCompleto());
        alunoExistente.setIdade(alunoAtualizado.getIdade());
        alunoExistente.setDataDeNascimento(alunoAtualizado.getDataDeNascimento());

        return repository.save(alunoExistente);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }

}
