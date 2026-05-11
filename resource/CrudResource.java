package com.example.app.resource;

import java.io.Serializable;
import java.util.List;

import org.springframework.http.ResponseEntity;

public interface CrudResource <T, PK extends Serializable>{
	
	ResponseEntity<T> findById(Integer id);
	
	ResponseEntity<Void> save(T entity);
	
	ResponseEntity<Void> update(PK id, T entity);
	
	ResponseEntity<Void> delete(T entity);
	
	ResponseEntity<List<T>> findAll();
	
}
