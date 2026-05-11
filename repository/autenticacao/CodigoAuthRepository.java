package com.example.app.repository.autenticacao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.app.model.autenticacao.CodigoAuth;
import java.util.List;

@Repository
public interface CodigoAuthRepository extends JpaRepository<CodigoAuth, Integer> {
    List<CodigoAuth> findByIdTabelaOrigemOrderByDtInclusaoDesc(Integer id);
}
