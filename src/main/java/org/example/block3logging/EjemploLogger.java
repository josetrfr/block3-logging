package org.example.block3logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class EjemploLogger implements CommandLineRunner {

    Logger log = LoggerFactory.getLogger(EjemploLogger.class);


    @Override
    public void run(String... args) throws Exception {
        log.info("Mensaje de información");
        log.warn("Mensaje de advertencia");
        log.error("Mensaje de error guardado en el fichero");
    }
}
