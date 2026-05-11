package com.example.app.service;

import java.io.Serializable;
import java.util.List;

public interface CrudService <T, PK extends Serializable> {
	
	T findById(Integer id);
	
	T save(T entity);
	
	T update(PK id, T entity);
	
	void delete(T entity);
	
	List<T> findAll();

}
