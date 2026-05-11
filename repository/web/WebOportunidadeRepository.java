package com.example.app.repository.web;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.example.app.model.web.WebOportunidade;

@Repository
public interface WebOportunidadeRepository extends JpaRepository<WebOportunidade, Integer> {

	@Transactional(readOnly = true)
	@Query("SELECT op FROM WebOportunidade op WHERE op.status = '1' AND op.dataVaga >= CURRENT_DATE()")
	List<WebOportunidade> findOportunidades();
	
	@Transactional(readOnly = true)
	@Query("SELECT op FROM WebOportunidade op WHERE op.tipoVaga = :tipoVaga AND op.status = '1' AND op.dataVaga >= CURRENT_DATE() ")
	List<WebOportunidade> findByTipoVaga(@Param("tipoVaga") String tipoVaga);
}
