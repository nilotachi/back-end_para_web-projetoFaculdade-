package com.example.tarefas.api.controller;


import com.example.tarefas.api.dto.TarefaRequest;
import com.example.tarefas.api.dto.TarefaResponse;
import com.example.tarefas.api.service.TarefaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.net.URI;
import java.util.List;


@RestController
@RequestMapping("/api/tarefas")
public class TarefaController {


	private final TarefaService service;


	public TarefaController(TarefaService service) {
		this.service = service;
	}


	@PostMapping
	public ResponseEntity<TarefaResponse> criar(@Valid @RequestBody TarefaRequest request) {
		TarefaResponse criado = service.criar(request);
		return ResponseEntity.created(URI.create("/api/tarefas/" + criado.getId())).body(criado);
	}


	@GetMapping
	public List<TarefaResponse> listar() {
		return service.listar();
	}


	@GetMapping("/{id}")
	public TarefaResponse buscarPorId(@PathVariable Long id) {
		return service.buscarPorId(id);
	}


	@PutMapping("/{id}")
	public TarefaResponse atualizar(@PathVariable Long id, @Valid @RequestBody TarefaRequest request) {
		return service.atualizar(id, request);
	}


	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void remover(@PathVariable Long id) {
		service.remover(id);
	}
}