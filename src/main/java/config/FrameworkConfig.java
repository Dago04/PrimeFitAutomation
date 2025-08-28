package config;

import org.aeonbits.owner.Config; // Importing the OWNER library for configuration management

@Config.Sources({
        "system:properties", // Load properties from system properties
        "classpath:config/qa.properties",
        "file:src/test/resources/config/qa.properties"// Fallback to a default properties file
})

public interface FrameworkConfig extends Config {
    @Key("baseUrl") @DefaultValue("https://staging.primefit.coach/login") String baseUrl(); // Base URL of the application
    @DefaultValue("chrome") @Key("browser") String browser();
    @DefaultValue("false") @Key("headless") boolean headless();
    @DefaultValue("10") @Key("timeoutSeconds") int timeoutSeconds();
}
