package com.example.tarefas.api.exception;


import java.time.OffsetDateTime;
import java.util.List;


public class ApiError {
	private OffsetDateTime timestamp = OffsetDateTime.now();
	private int status;
	private String error;
	private String message;
	private List<String> fieldErrors;


	public OffsetDateTime getTimestamp() { return timestamp; }
	public void setTimestamp(OffsetDateTime timestamp) { this.timestamp = timestamp; }


	public int getStatus() { return status; }
	public void setStatus(int status) { this.status = status; }


	public String getError() { return error; }
	public void setError(String error) { this.error = error; }


	public String getMessage() { return message; }
	public void setMessage(String message) { this.message = message; }


	public List<String> getFieldErrors() { return fieldErrors; }
	public void setFieldErrors(List<String> fieldErrors) { this.fieldErrors = fieldErrors; }
}