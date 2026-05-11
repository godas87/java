package com.example.app.repository.web;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.app.model.web.ConveniosWeb;

@Repository
public interface ConveniosWebRepository extends JpaRepository<ConveniosWeb, Integer> {

	@Query (value = "select " + 
			" a.*" + 
			" nome_fantasia, " + 
			" area_atuacao," + 
			" num_convenio || '/' || extract(year from dt_despacho) as numero_convenio," + 
			" to_char(dt_contrato,'dd/mm/yyyy') || ' a ' || to_char(dt_vencimento,'dd/mm/yyyy') as vigencia," + 
			" desconto," + 
			" beneficio," + 
			" case benefeciado when 'I' then 'Inscritos adimplentes da instituição' when 'F' then 'Funcionários da instituição' else 'Inscritos adimplentes e funcionários da instituição' end benefeciado" + 
			" from" + 
			" con_convenio a" + 
			" left join pub_pessoa b on a.idpessoa = b.idpessoa" + 
			" where status = 'D'" + 
			" and dt_vencimento >= now()" + 
			" order by area_atuacao,nome_fantasia", nativeQuery = true)
	List<ConveniosWeb> getActiveConvenios();
	
}
