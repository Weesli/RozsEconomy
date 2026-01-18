package net.weesli.impl;

import com.dunystudios.hytale.plugins.IEcoAPI;
import net.weesli.model.User;

import java.util.UUID;

public class Economy implements IEcoAPI {
    @Override
    public float getBalance(UUID uuid) {
        return User.get(uuid).getBalance();
    }

    @Override
    public void addBalance(UUID uuid, float v) {
        User.get(uuid).setBalance(v);
    }

    @Override
    public void removeBalance(UUID uuid, float v) {
        User.get(uuid).setBalance(v);
    }

    @Override
    public void setBalance(UUID uuid, float v) {
        User.get(uuid).setBalance(v);
    }
}
