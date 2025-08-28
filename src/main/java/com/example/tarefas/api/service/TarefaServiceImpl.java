package com.example.tarefas.api.service;

import com.example.tarefas.api.dto.TarefaRequest;
import com.example.tarefas.api.dto.TarefaResponse;
import com.example.tarefas.api.exception.RecursoNaoEncontradoException;
import com.example.tarefas.domain.model.Tarefa;
import com.example.tarefas.domain.repository.TarefaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TarefaServiceImpl implements TarefaService {

    private final TarefaRepository repository;

    public TarefaServiceImpl(TarefaRepository repository) {
        this.repository = repository;
    }

    private TarefaResponse toResponse(Tarefa entity) {
        return new TarefaResponse(
                entity.getId(),
                entity.getNome(),
                entity.getDataEntrega(),
                entity.getResponsavel()
        );
    }

    @Override
    @Transactional
    public TarefaResponse criar(TarefaRequest request) {
        Tarefa entity = new Tarefa();
        entity.setNome(request.getNome());
        entity.setDataEntrega(request.getDataEntrega());
        entity.setResponsavel(request.getResponsavel());
        Tarefa salvo = repository.save(entity);
        return toResponse(salvo);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TarefaResponse> listar() {
        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .toList(); // requer Java 16+ (ok no Java 17/21)
    }

    @Override
    @Transactional(readOnly = true)
    public TarefaResponse buscarPorId(Long id) {
        Tarefa entity = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Tarefa não encontrada: " + id));
        return toResponse(entity);
    }

    @Override
    @Transactional
    public TarefaResponse atualizar(Long id, TarefaRequest request) {
        Tarefa entity = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Tarefa não encontrada: " + id));

        entity.setNome(request.getNome());
        entity.setDataEntrega(request.getDataEntrega());
        entity.setResponsavel(request.getResponsavel());
        Tarefa salvo = repository.save(entity);
        return toResponse(salvo);
    }

    @Override
    @Transactional
    public void remover(Long id) {
        if (!repository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Tarefa não encontrada: " + id);
        }
        repository.deleteById(id);
    }
}
