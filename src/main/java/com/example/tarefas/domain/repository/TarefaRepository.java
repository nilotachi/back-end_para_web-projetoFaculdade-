package com.example.tarefas.domain.repository;


import com.example.tarefas.domain.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;


public interface TarefaRepository extends JpaRepository<Tarefa, Long> { }