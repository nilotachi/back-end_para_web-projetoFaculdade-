package com.example.tarefas.api.exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


import java.util.List;


@RestControllerAdvice
public class GlobalExceptionHandler {


	@ExceptionHandler(RecursoNaoEncontradoException.class)
	public ResponseEntity<ApiError> handleNotFound(RecursoNaoEncontradoException ex) {
		ApiError err = new ApiError();
		err.setStatus(HttpStatus.NOT_FOUND.value());
		err.setError("Not Found");
		err.setMessage(ex.getMessage());
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(err);
	}


	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException ex) {
		ApiError err = new ApiError();
		err.setStatus(HttpStatus.BAD_REQUEST.value());
		err.setError("Validation Error");
		err.setMessage("Requisição inválida");
		List<String> fields = ex.getBindingResult().getFieldErrors().stream()
		.map(fe -> fe.getField() + ": " + (fe.getDefaultMessage() != null ? fe.getDefaultMessage() : "inválido"))
		.toList();
		err.setFieldErrors(fields);
		return ResponseEntity.badRequest().body(err);
	}
}