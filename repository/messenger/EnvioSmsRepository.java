package com.example.app.repository.messenger;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.app.model.messenger.EnvioSms;
import java.util.Optional;

@Repository
public interface EnvioSmsRepository extends JpaRepository<EnvioSms, Integer> {

    Optional<EnvioSms> findFirstByMessageid(String messageid);

}
