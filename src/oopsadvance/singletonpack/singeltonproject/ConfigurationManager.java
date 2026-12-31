package oopsadvance.singletonpack.singeltonproject;

import java.util.HashMap;
import java.util.Map;

public class ConfigurationManager
{
    private static ConfigurationManager instance;


    private Map<String, String> config;


    private ConfigurationManager() {
        System.out.println("Loading configuration...");

        config = new HashMap<>();
        config.put("db.url", "jdbc:mysql://localhost:3306/bankdb");
        config.put("db.user", "admin");
        config.put("db.password", "password123");
    }


    public static ConfigurationManager getInstance() {

        if (instance == null) {
            instance = new ConfigurationManager();
        }

        return instance;
    }

    public String getProperty(String key)
    {
        return config.get(key);
    }
}
