package net.weesli.config;

import net.weesli.EconomyPlugin;

public class Config {

    public DatabaseSection database;
    public Messages messages;

    public static class Messages {
        public String money;
    }

    public static class DatabaseSection {
        public String driver;
        public String host;
        public int port;
        public String database;
        public String username;
        public String password;

        public DatabaseSection(){}

        public String toUrl(){
            switch (driver.toLowerCase()){
                case "mysql" -> {
                    return "jdbc:mysql://" + host + ":" + port + "/" + database + "?createDatabaseIfNotExist=true";
                }
                case "sqlite" -> {
                    return "jdbc:sqlite:" + EconomyPlugin.getInstance().getDataDirectory().resolve("database.db").toAbsolutePath().toString();
                }
            }
            return null;
        }
    }

}
