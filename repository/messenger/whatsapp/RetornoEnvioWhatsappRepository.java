package com.example.app.repository.messenger.whatsapp;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.app.model.messenger.EnvioWhatsApp;
import com.example.app.model.messenger.RetornoEnvioWhatsapp;

@Repository
public interface RetornoEnvioWhatsappRepository extends JpaRepository<RetornoEnvioWhatsapp, Integer> {
}
