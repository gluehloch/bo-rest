package de.betoffice.web.boot;

import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.TimeZone;

import jakarta.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.core.env.Environment;

/**
 * For local development, add this parameter to the VM options: {@code -Dspring.profiles.active=dev }
 */
@SpringBootApplication(exclude = DataSourceAutoConfiguration.class, scanBasePackages = { "de.betoffice" })
public class BetofficeBootApplication extends SpringBootServletInitializer {

    // Anmekung: Muss @autowired bleiben da sonst die WAR Variante nicht vom Container nicht gestartet werden kann.
    @Autowired
    private Environment env;

    public BetofficeBootApplication() {
    }

    public static void main(String[] args) {
        // Preferred (Java 8+)
        ZoneId zoneId = ZoneId.systemDefault();
        System.out.println("ZoneId.systemDefault(): " + zoneId);

        // java.util.TimeZone
        TimeZone tz = TimeZone.getDefault();
        System.out.println("TimeZone.getDefault().getID(): " + tz.getID());

        // System property (may be null or not set)
        String prop = System.getProperty("user.timezone");
        System.out.println("System.getProperty(\"user.timezone\"): " + prop);

        // Current offset for the runtime timezone
        ZoneOffset offset = ZonedDateTime.now(zoneId).getOffset();
        System.out.println("Current offset: " + offset);

        SpringApplication.run(BetofficeBootApplication.class, args);
    }

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(BetofficeBootApplication.class);
    }

    @PostConstruct
    public void onStartup() {
        final var profiles = env.getActiveProfiles();
        System.out.println(String.format("Activated spring profile: %s", profilesToString(profiles)));
    }

    private String profilesToString(String[] profiles) {
        return String.join(",", profiles);
    }

}
