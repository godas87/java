package com.example.app.repository.messenger.whatsapp;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.app.model.messenger.TemplateMsgWhatsApp;

import java.util.Optional;

@Repository
public interface TemplateWhatsappRepository extends JpaRepository<TemplateMsgWhatsApp, Integer> {

    Optional<TemplateMsgWhatsApp> findByIdAndAtivoIsTrue(Integer id);
}
