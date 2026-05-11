package com.example.app.repository.messenger.whatsapp;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.app.model.messenger.ParamEnvioWhatsapp;

@Repository
public interface ParamEnvioWhatsappRepository extends JpaRepository<ParamEnvioWhatsapp, Integer> {
}
