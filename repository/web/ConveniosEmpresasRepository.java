package com.example.app.repository.web;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.app.model.web.ConveniosEmpresas;

@Repository
public interface ConveniosEmpresasRepository extends JpaRepository<ConveniosEmpresas, Integer>{

	@Query (value = "select * from con_convenio_empresa order by nome_fantasia", nativeQuery = true)
	List<ConveniosEmpresas> getNomefantasia();
	
}
