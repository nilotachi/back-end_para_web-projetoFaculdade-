package com.example.tarefas.api.service;


import com.example.tarefas.api.dto.TarefaRequest;
import com.example.tarefas.api.dto.TarefaResponse;
import java.util.List;


public interface TarefaService {
	TarefaResponse criar(TarefaRequest request);
	List<TarefaResponse> listar();
	TarefaResponse buscarPorId(Long id);
	TarefaResponse atualizar(Long id, TarefaRequest request);
	void remover(Long id);
}