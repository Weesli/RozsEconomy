package net.weesli.model;

import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.Universe;
import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;
import net.weesli.EconomyPlugin;
import org.jetbrains.annotations.NotNull;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.UUID;

@DatabaseTable(tableName = "players_cache")
public class User {
    @DatabaseField(id = true)
    private UUID uuid;
    @DatabaseField
    private String name;
    @DatabaseField
    private Float balance;

    public User(){}

    public User(@NotNull UUID uuid, @NotNull String name){
        this.uuid = uuid;
        this.name = name;
        this.balance = 0f;
    }

    public Float getBalance() {
        return balance;
    }

    public void setBalance(float balance) {
        triggerEvent(this.balance = balance);
    }

    public void addBalance(float balance) {
        triggerEvent(this.balance+balance);
    }

    public void removeBalance(float balance) {
        triggerEvent(this.balance - balance);
    }

    private void triggerEvent(float newBalance){ // this is for event-system
        this.balance = newBalance;
        save();
    }

    private void save(){
        try {
            EconomyPlugin.getInstance().getDatabaseSource().getUserDao().update(this);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @NotNull
    public static User get(UUID uuid) {
        try {
            Collection<User> users = EconomyPlugin.getInstance().getDatabaseSource().getUserDao().queryForEq("uuid", uuid);

            if (users != null && !users.isEmpty()) {
                return users.iterator().next();
            }

            PlayerRef player = Universe.get().getPlayer(uuid);
            User user = new User(uuid, player.getUsername());

            EconomyPlugin.getInstance().getDatabaseSource().getUserDao().create(user);
            return user;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    @NotNull
    public static Collection<User> getAll() {
        try {
            Collection<User> users = EconomyPlugin.getInstance().getDatabaseSource().getUserDao().queryForAll();
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
        return new ArrayList<>();
    }
}
