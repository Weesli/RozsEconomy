package net.weesli.storage;

import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.dao.DaoManager;
import com.j256.ormlite.jdbc.JdbcPooledConnectionSource;
import com.j256.ormlite.support.ConnectionSource;
import com.j256.ormlite.table.TableUtils;
import net.weesli.EconomyPlugin;
import net.weesli.config.Config;
import net.weesli.model.User;

import java.sql.SQLException;

public class DatabaseSource {

    private final ConnectionSource connectionSource;

    private Dao<User, String> userDao;

    public DatabaseSource() throws SQLException {
        Config.DatabaseSection dbConfig = EconomyPlugin.getInstance().getConfigManager().getConfig().database;

        String url = dbConfig.toUrl();

        if (dbConfig.driver.equalsIgnoreCase("sqlite")) {
            this.connectionSource = new JdbcPooledConnectionSource(url);
        } else {
            this.connectionSource = new JdbcPooledConnectionSource(url, dbConfig.username, dbConfig.password);
        }

        TableUtils.createTableIfNotExists(connectionSource, User.class);
        userDao = DaoManager.createDao(connectionSource, User.class);
    }

    public ConnectionSource getConnectionSource() {
        return connectionSource;
    }

    public void close() throws Exception {
        if (connectionSource != null) {
            connectionSource.close();
        }
    }

    public Dao<User, String> getUserDao() {
        return userDao;
    }
}