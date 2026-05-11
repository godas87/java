package com.example.app.repository.web;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import com.example.app.model.web.ItemListaConvenios;

public interface ItemListaConveniosEmpresasRepository extends JpaRepository<ItemListaConvenios, Integer>{

	@Transactional(readOnly = false)
	@Query(value ="select distinct b.area_atuacao " + 
			"from con_convenio a " + 
			"left join pub_pessoa b on a.idpessoa = b.idpessoa " + 
			"where status = 'D' " + 
			"and dt_vencimento >= now() " + 
			"order by area_atuacao", nativeQuery = true )
	List<ItemListaConvenios> getAllAreasdeAtuacao();
	
}
