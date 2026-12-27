package utils;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.time.Duration;
import java.util.Properties;

public final class Config {
    private static final Properties settings = new Properties();

    static {
        try (var file = Config.class.getResourceAsStream("/config.properties")) {
            if (file == null) {
                throw new IllegalStateException("Не найден config.properties");
            }
            settings.load(file);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private Config() {
    }

    public static String get(String key) {
        return System.getProperty(key, settings.getProperty(key));
    }

    public static Duration timeout() {
        return Duration.ofSeconds(Long.parseLong(get("timeout")));
    }
}
