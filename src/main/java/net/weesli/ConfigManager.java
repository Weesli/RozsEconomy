package net.weesli;

import net.weesli.config.Config;
import net.weesli.rozsconfig.serializer.ConfigMapper;

public class ConfigManager {

    private final ConfigMapper mapper;

    private Config config;

    public ConfigManager(){
        mapper = ConfigMapper.of(Config.class)
                .load(EconomyPlugin.getInstance().getClass().getResourceAsStream("config.yml"))
                .file(EconomyPlugin.getInstance().getDataDirectory().resolve("config.yml").toFile());
        reload();
        save();
    }

    public void reload(){
        config = mapper.build();
    }

    public void save(){
        mapper.save(config);
    }

    public Config getConfig() {
        return config;
    }
}
