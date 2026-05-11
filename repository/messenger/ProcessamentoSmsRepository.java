package com.example.app.repository.messenger;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.app.model.messenger.ProcessamentoSms;

@Repository
public interface ProcessamentoSmsRepository extends JpaRepository<ProcessamentoSms, Integer> {
}
