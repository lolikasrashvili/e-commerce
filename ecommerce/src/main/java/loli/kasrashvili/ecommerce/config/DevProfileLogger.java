package loli.kasrashvili.ecommerce.config;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
public class DevProfileLogger {
    private static final Logger log = LoggerFactory.getLogger(DevProfileLogger.class);

    @PostConstruct
    public void init() {
        log.info("Application started with DEV profile");
    }
}
