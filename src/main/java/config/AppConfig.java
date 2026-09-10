package config;

import io.github.cdimascio.dotenv.Dotenv;

public class AppConfig {

    private static final Dotenv dotenv = Dotenv.configure().load();

    public static final String DB_URL =
            dotenv.get("DB_URL");

    public static final String DB_USERNAME =
            dotenv.get("DB_USERNAME");

    public static final String DB_PASSWORD =
            dotenv.get("DB_PASSWORD");

    public static final String MAIL_USERNAME =
            dotenv.get("MAIL_USERNAME");

    public static final String MAIL_PASSWORD =
            dotenv.get("MAIL_PASSWORD");
}