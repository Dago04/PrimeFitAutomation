package config;
import org.aeonbits.owner.ConfigFactory;

public class ConfigManager {
    private static final FrameworkConfig CONFIG = ConfigFactory.create(FrameworkConfig.class,System.getProperties());
    private ConfigManager(){} // Private constructor to prevent instantiation
    public static FrameworkConfig get() {return CONFIG;}
}
