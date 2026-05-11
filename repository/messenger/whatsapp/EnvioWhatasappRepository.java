package com.example.app.repository.messenger.whatsapp;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.app.model.messenger.EnvioWhatsApp;

import java.util.Optional;

@Repository
public interface EnvioWhatasappRepository extends JpaRepository<EnvioWhatsApp, Integer> {

    Optional<EnvioWhatsApp> findByMessageId(String messageId);
}
